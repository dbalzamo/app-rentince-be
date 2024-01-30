package app.rentice.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.rentice.en.ERole;
import app.rentice.model.Role;
import app.rentice.model.User;
import app.rentice.payload.request.LoginRequest;
import app.rentice.payload.request.SignupRequest;
import app.rentice.payload.response.UserInfoResponse;
import app.rentice.repository.RepoUsers;
import app.rentice.security.jwt.JwtUtils;
import app.rentice.security.services.UserDetailsImpl;
import app.rentice.service.RoleService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600, allowCredentials = "true")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private JwtUtils jwtUtils;
	@Autowired
	private RepoUsers userRepository;
	@Autowired
	private RoleService roleService;
	@Autowired
	private MessageSource messageSource;	
	
	
	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
		logger.info("START AuthController::authenticateUser with username: {}", loginRequest.getUsername());

		
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

		SecurityContextHolder.getContext().setAuthentication(authentication);

		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

		ResponseCookie jwtCookie = jwtUtils.generateJwtCookie(userDetails);

		List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
				.collect(Collectors.toList());
		
		
		logger.info("END AuthController::authenticateUser");
		return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, jwtCookie.toString())
				.body(new UserInfoResponse(userDetails.getId(), userDetails.getUsername(), userDetails.getEmail(), roles, jwtCookie.toString()));
	}

	
	@PostMapping("/signout")
	public ResponseEntity<?> logoutUser() {
		logger.info("START AuthController::signout");
		
		ResponseCookie cookie = jwtUtils.getCleanJwtCookie();
		return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(messageSource.getMessage("signed.out", null, LocaleContextHolder.getLocale()));
	}

	
	@PostMapping("/signup")
	public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
		logger.info("START AuthController::registerUser with parameter: username: {}, email: {}", signUpRequest.getUsername(), signUpRequest.getEmail());

		
		if (userRepository.existsByUsername(signUpRequest.getUsername())) {
			return ResponseEntity.badRequest().body(messageSource.getMessage("username.taken.error", null, LocaleContextHolder.getLocale()));
		}
		if (userRepository.existsByEmail(signUpRequest.getEmail())) {
			return ResponseEntity.badRequest().body(messageSource.getMessage("email.taken.error", null, LocaleContextHolder.getLocale()));
		}
		
		User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(), encoder.encode(signUpRequest.getPassword()));

		Set<Role> roles = new HashSet<>();
		Role userRole = roleService.getRole(ERole.ROLE_USER);
		roles.add(userRole);

		user.setRole(roles);
		userRepository.save(user);
		
		
		logger.info("END AuthController::registerUser");
		return ResponseEntity.ok(messageSource.getMessage("registration.successful", null, LocaleContextHolder.getLocale()));
	}	
}