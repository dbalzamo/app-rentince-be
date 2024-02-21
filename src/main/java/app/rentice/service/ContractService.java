package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.model.Contract;

public interface ContractService
{
	public List<Contract> findAllContract();

	public Contract findByIdContract(Long idContract);

	public Contract saveContract(Contract contract);
	
	public Contract updateContract(Contract contract);
	
	public String deleteContractById(Long idContract);

	public Long countContract();

	public List<Contract> findContractByidCustomer(Long idCustomer);

}