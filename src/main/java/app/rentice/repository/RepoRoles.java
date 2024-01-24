package app.rentice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.ERole;
import app.rentice.model.Role;

@Repository
public interface RepoRoles extends JpaRepository<Role, Long> {

	Optional<Role> findByRole(ERole role);
	
}
