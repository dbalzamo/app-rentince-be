package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.Contract;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>
{
	
}
