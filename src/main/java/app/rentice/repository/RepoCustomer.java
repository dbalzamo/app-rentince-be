package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.Customer;


@Repository
public interface RepoCustomer extends JpaRepository<Customer, Long>{

}