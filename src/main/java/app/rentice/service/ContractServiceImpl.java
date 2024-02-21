package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Contract;
import app.rentice.repository.ContractRepository;

@Service
public class ContractServiceImpl implements ContractService
{
	@Autowired
	private ContractRepository contractRepository;
	
	@Override
	public List<Contract> findAllContract()
	{
		return contractRepository.findAll();
	}

	@Override
	public Contract findByIdContract(Long idContract)
	{
		return contractRepository.findByIdContract(idContract);
	}

	@Override
	public Contract saveContract(Contract contract)
	{
		return contractRepository.save(contract);
	}

	@Override
	public Contract updateContract(Contract contract)
	{
		return contractRepository.save(contract);
	}

	@Override
	public String deleteContractById(Long idContract) {
		contractRepository.deleteById(idContract);
		return "Contract deleted successfully.";
	}

	@Override
	public Long countContract() {
		return contractRepository.count();
	}

	@Override
	public List<Contract> findContractByidCustomer(Long idCustomer) {
		return contractRepository.findContractByidCustomer(idCustomer);
	}

}