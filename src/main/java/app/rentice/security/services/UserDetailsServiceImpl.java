package app.rentice.security.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import app.rentice.model.User;
import app.rentice.repository.RepoUsers;
import app.rentice.service.LocaleService;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
	private RepoUsers repoUsers;
	@Autowired
	private LocaleService localeService;

	
	@Override
	@Transactional
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repoUsers.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException(localeService.showTranslateMessage("user.not.found") + username));
		
		return UserDetailsImpl.build(user);
	}

}