package app.rentice.service;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import app.rentice.en.ERole;
import app.rentice.model.Role;
import app.rentice.repository.RepoRoles;

@Service
public class RoleService {

	@Autowired
	private RepoRoles repoRoles;
	@Autowired
	private MessageSource messageSource;
	
	
	public Role getRole(ERole eRole) {
		return repoRoles.findByRole(eRole).orElseThrow(() -> new NoSuchElementException(messageSource.getMessage("role.not.found", null, LocaleContextHolder.getLocale())));
	}
	
	
	public Set<Role> checkRole(String roleToAssign) {
		Set<Role> userRoles = new HashSet<Role>();
		Role role = null;
				
		switch (roleToAssign) {
			case "admin":
				role = getRole(ERole.ROLE_ADMIN);
				userRoles.add(role);
				role = getRole(ERole.ROLE_MODERATOR);
				userRoles.add(role);
				role = getRole(ERole.ROLE_USER);
				userRoles.add(role);
				break;
			case "mod":
				role = getRole(ERole.ROLE_MODERATOR);
				userRoles.add(role);
				role = getRole(ERole.ROLE_USER);
				userRoles.add(role);
				break;
			case "user":
				role = getRole(ERole.ROLE_USER);
				userRoles.add(role);
				break;
			default:
				throw new NoSuchElementException(messageSource.getMessage("role.not.found", null, LocaleContextHolder.getLocale()));
		}	
		return userRoles;
	}
	
}