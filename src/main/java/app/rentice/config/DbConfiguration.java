package app.rentice.config;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import app.rentice.en.ERole;
import app.rentice.model.Role;
import app.rentice.model.User;
import app.rentice.repository.RepoRoles;
import app.rentice.repository.RepoUsers;
import app.rentice.security.jwt.AuthEntryPointJwt;
import app.rentice.service.LocaleService;

@Configuration
public class DbConfiguration {
	
	private static final Logger logger = LoggerFactory.getLogger(AuthEntryPointJwt.class);

	@Autowired
	private RepoRoles repoRoles;
	@Autowired
	private RepoUsers repoUsers;
	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private LocaleService localeService;

	@Bean
	public boolean saveRoles() {
		Role role = null;
		
		if (repoRoles.findAll().isEmpty()) {
			logger.info("START DbConfiguration::saveRoles");
			role = new Role();
			role.setRole(ERole.ROLE_USER);
			repoRoles.save(role);

			role = new Role();
			role.setRole(ERole.ROLE_ADMIN);
			repoRoles.save(role);

			role = new Role();
			role.setRole(ERole.ROLE_MODERATOR);
			repoRoles.save(role);
			
			role = new Role();
			role.setRole(ERole.ROLE_SUPERADMIN);
			repoRoles.save(role);
		}
		logger.info("END DbConfiguration::saveRoles");
		return true;
	}

	@Bean
	public boolean saveAdmin() {
		User user = new User();
		Set<Role> roles= new HashSet<>();
		Role role=null;
		
		if (repoUsers.findAll().isEmpty()) {
			logger.info("START DbConfiguration::saveAdmin");
			user.setUsername("admin");
			user.setPassword(encoder.encode("admin"));
			user.setEmail("admin@admin.it");
			
			role=repoRoles.findByRole(ERole.ROLE_SUPERADMIN).orElseThrow(()->new NoSuchElementException(localeService.showTranslateMessage("role.not.found")));
			roles.add(role);
			user.setRole(roles);
			repoUsers.save(user);
		}
		logger.info("END DbConfiguration::saveAdmin");
		return true;
	}
}