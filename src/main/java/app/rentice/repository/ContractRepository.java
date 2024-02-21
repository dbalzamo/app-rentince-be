package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import app.rentice.model.Contract;

import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>
{
    @Query(nativeQuery = true, value ="SELECT * from contracts where id_customer = ?")
	List<Contract> findContractByidCustomer(Long idCustomer);

    Contract findByIdContract(Long idContract);
}