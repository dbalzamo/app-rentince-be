package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.User;
import app.rentice.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public List<User> findAllUser()
	{
		return userRepository.findAll();
	}

	@Override
	public User saveUser(User user)
	{
		return userRepository.save(user);
	}

	@Override
	public User updateUser(User user)
	{
		return userRepository.save(user);
	}

	@Override
	public String deleteUserById(Long idUser)
	{
		userRepository.deleteById(idUser);
		return "User deleted succesfully";
	}

	@Override
	public User findUserById(Long idUser) {
		return userRepository.findById(idUser).orElse(null) ;
	}

}
