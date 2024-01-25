package app.rentice.service;

import java.util.List;

import app.rentice.model.User;

public interface UserService {

	public List<User> findAllUser();
	
	public User saveUser(User user);
	
	public User updateUser(User user);
	
	public String deleteUserById(Long idUser);
}
