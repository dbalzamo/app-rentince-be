package app.rentice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.User;
import app.rentice.repository.RepoUsers;
import app.rentice.service.RoleService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/permission")
public class AdminController {
	
	private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

	@Autowired
	private RepoUsers repoUsers;
	@Autowired
	private RoleService roleService;
	@Autowired
	private MessageSource messageSource;
	
	
	@PostMapping("/assignPermission")
	public String assignPermission(@RequestParam(name = "role") String permission, @RequestParam(name = "username") String username) {
		logger.info("START RolesController::assignPermission with username: {}", username);
		
		User user = repoUsers.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(messageSource.getMessage("user.not.found", null, LocaleContextHolder.getLocale()) + username));
		
		user.setRole(roleService.checkRole(permission));
		repoUsers.save(user);
		
		logger.info("END RolesController::assignPermission successfully");
		return "New permission successfully assigned";
	}
	
}