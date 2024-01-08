package com.test.security.demo.security.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.test.security.demo.constants.AuthenticationConstants;
import com.test.security.demo.model.User;
import com.test.security.demo.repository.RepoUsers;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
	private RepoUsers repoUsers;


	@Override
	@Transactional
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repoUsers.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException(AuthenticationConstants.USER_NOT_FOUND + username));
		
		return UserDetailsImpl.build(user);
	}

}