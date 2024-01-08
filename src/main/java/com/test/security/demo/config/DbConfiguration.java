package com.test.security.demo.config;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.test.security.demo.constants.AuthenticationConstants;
import com.test.security.demo.model.ERole;
import com.test.security.demo.model.Role;
import com.test.security.demo.model.User;
import com.test.security.demo.repository.RepoRoles;
import com.test.security.demo.repository.RepoUsers;
import com.test.security.demo.security.jwt.AuthEntryPointJwt;

@Configuration
public class DbConfiguration {

	@Autowired
	private RepoRoles repoRoles;

	@Autowired
	RepoUsers repoUsers;
	

	@Autowired
	PasswordEncoder encoder;

	private static final Logger logger = LoggerFactory.getLogger(AuthEntryPointJwt.class);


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
			
			role=repoRoles.findByRole(ERole.ROLE_SUPERADMIN).orElseThrow(()->new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND));
			roles.add(role);
			user.setRole(roles);
			repoUsers.save(user);
		}
		logger.info("END DbConfiguration::saveAdmin");
		return true;
	}
}
