package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
