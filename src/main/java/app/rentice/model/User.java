package app.rentice.model;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

// Authentication Model
@Data
@NoArgsConstructor
@Entity
@Table(name = "USERS", uniqueConstraints = { 
				@UniqueConstraint(columnNames = "username"),
				@UniqueConstraint(columnNames = "email") 
				})
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Username cannon't be blank")
	@Size(max = 20)
	private String username;

	@NotBlank(message = "Password cannon't be blank")
	@Size(max = 120)
	private String password;

	@NotBlank(message = "Email cannon't be blank")
	@Size(max = 50)
	@Email
	private String email;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "users_roles", joinColumns = @JoinColumn(name = "user_id"), 
	inverseJoinColumns = @JoinColumn(name = "role_id"))
	private Set<Role> role = new HashSet<Role>();
	
	public User(String username, String email, String password) {
		this.username = username;
		this.email = email;
		this.password = password;
	}
}