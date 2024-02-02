package app.rentice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.model.User;
import app.rentice.payload.request.AssignPermissionRequest;
import app.rentice.repository.RepoUsers;
import app.rentice.service.LocaleService;
import app.rentice.service.RoleService;

@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/permission")
public class AdminController {
	
	private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

	@Autowired
	private RepoUsers repoUsers;
	@Autowired
	private RoleService roleService;
	@Autowired
	private LocaleService localeService;
	
	
	@PostMapping("/assignPermission")
	public String assignPermission(@RequestBody AssignPermissionRequest assignPermissionRequest) {
		logger.info("START RolesController::assignPermission with username: {}", assignPermissionRequest.getUsername());
		
		User user = repoUsers.findByUsername(assignPermissionRequest.getUsername()).orElseThrow(() -> new UsernameNotFoundException(localeService.showTranslateMessage("user.not.found") + assignPermissionRequest.getUsername()));
		
		user.setRole(roleService.checkRole(assignPermissionRequest.getRole()));
		repoUsers.save(user);
		
		logger.info("END RolesController::assignPermission successfully");
		return localeService.showTranslateMessage("permission.assigned.success");
	}
	
}