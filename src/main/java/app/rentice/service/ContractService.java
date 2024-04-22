package app.rentice.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.ContractDto;
import app.rentice.model.Contract;
import jakarta.servlet.http.HttpServletResponse;

public interface ContractService
{
	public List<Contract> findAllContract();

	public Contract findByIdContract(Long idContract);

    ContractDto saveContract(ContractDto contractDto);
	/*Contract saveContract(Contract contract);*/
    public Contract updateContract(Contract contract);
	
	public String deleteContractById(Long idContract);

	public Long countContract();

	public List<Contract> findContractByidCustomer(Long idCustomer);

	public List<Contract> searchContractsByCustomer(String codice,Long idCustomer);

}