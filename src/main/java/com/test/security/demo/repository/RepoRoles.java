package com.test.security.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.security.demo.model.ERole;
import com.test.security.demo.model.Role;

@Repository
public interface RepoRoles extends JpaRepository<Role, Long> {

	Optional<Role> findByRole(ERole role);
	
}
