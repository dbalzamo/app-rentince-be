package com.test.security.demo.service;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.security.demo.constants.AuthenticationConstants;
import com.test.security.demo.model.ERole;
import com.test.security.demo.model.Role;
import com.test.security.demo.repository.RepoRoles;

@Service
public class RoleService {

	@Autowired
	private RepoRoles repoRoles;
	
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
				throw new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND);
		}
		
		return userRoles;
	}
	

	public Role getRole(ERole eRole) {
		return repoRoles.findByRole(eRole).orElseThrow(() -> new NoSuchElementException(AuthenticationConstants.ROLE_NOT_FOUND));
	}
	
}