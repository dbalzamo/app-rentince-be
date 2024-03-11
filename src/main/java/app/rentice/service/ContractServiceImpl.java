package app.rentice.service;

import java.util.List;

import app.rentice.dto.ContractDto;
import app.rentice.model.Customer;
import app.rentice.repository.RepoCustomer;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Contract;
import app.rentice.repository.ContractRepository;

@Service
public class ContractServiceImpl implements ContractService {
    @Autowired
    private ContractRepository contractRepository;
    @Autowired
    private RepoCustomer repoCustomer;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<Contract> findAllContract() {
        return contractRepository.findAll();
    }

    @Override
    public Contract findByIdContract(Long idContract) {
        return contractRepository.findByIdContract(idContract);
    }

    @Override
    public Contract saveContract(ContractDto contractDto) {
        Customer customer = repoCustomer.findByIdCustomer(contractDto.getIdCustomer());
        Contract contract = toEntity(contractDto);
        contract.setCustomer(customer);

        return contractRepository.save(contract);
    }

    @Override
    public Contract updateContract(Contract contract) {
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

    @Override
    public List<Contract> searchContracts(String codice) {
        return contractRepository.searchContracts("%"+codice+"%");
    }


    public Contract toEntity(ContractDto contractDto) {
        return modelMapper.map(contractDto, Contract.class);
    }
}