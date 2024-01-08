package com.test.security.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.security.demo.constants.AuthenticationConstants;
import com.test.security.demo.model.User;
import com.test.security.demo.repository.RepoUsers;
import com.test.security.demo.service.RoleService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/permission")
public class AdminController {

	@Autowired
	private RepoUsers repoUsers;

	@Autowired
	private RoleService roleService;

	private static final Logger logger = LoggerFactory.getLogger(AdminController.class);
	
	// Autorizza privilegi o revoca privilegi => assegna un nuovo privilegio
	@PostMapping("/grantOrRevoke")
	public String grantOrRevokePermission(@RequestParam(name = "role") String permission, @RequestParam(name = "username") String username) {
		logger.info("START RolesController::grantOrRevokePermission with username: {}", username);
		
		User user = repoUsers.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(AuthenticationConstants.USER_NOT_FOUND + username));
		user.setRole(roleService.checkRole(permission));
		repoUsers.save(user);
		
		logger.info("END RolesController::grantOrRevokePermission successfully");
		return "New permission successfully assigned";
	}
	
	/*
	 * 
	@PostMapping("/grant/{isAdmin}")
	public String grantPermission(@PathVariable("isAdmin") boolean isAdmin, @RequestParam String username) {
		
		logger.info("START RolesController::grantPermission with username: {}", username);
		
		User user = repoUsers.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException(AuthenticationConstants.NOT_FOUND_DESCRIPTION + username));
		Role role = null;
		
		if (isAdmin) {
			role = repoRoles.findByrole(ERole.ROLE_MODERATOR).orElseThrow(() -> new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND));
			user.getRole().add(role);
			
			role = repoRoles.findByrole(ERole.ROLE_ADMIN).orElseThrow(() -> new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND));
			user.getRole().add(role);
			
			repoUsers.save(user);
			
			return "Admin permission granted.";
		}
		
		role = repoRoles.findByrole(ERole.ROLE_MODERATOR).orElseThrow(() -> new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND));
		user.getRole().add(role);
		
		repoUsers.save(user);
		
		logger.info("END RolesController::grantPermission successfully");
		return "Moderator Permission granted.";
	}

	@PostMapping("/revoke")
	public String revokePermission(@RequestParam String username, @RequestParam String roleToRevoke) {
		
		logger.info("START RolesController::revokePermission with username: {}", username);
		
		User user = repoUsers.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException(AuthenticationConstants.NOT_FOUND_DESCRIPTION + username));
		Set<Role> roles = roleService.checkRole(user.getRole(), roleToRevoke);
		
		if (roles != null) {
			user.setRole(roles);
			repoUsers.save(user);
			return "Permission revoked succesfully.";
		}
		
		repoUsers.delete(user);
		
		logger.info("END RolesController:revokePermission successfully");
		return "Main admin";
	}
	 * 
	 */
	
}