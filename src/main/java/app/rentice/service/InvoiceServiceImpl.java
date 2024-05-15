package app.rentice.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Contract;
import app.rentice.model.Customer;
import app.rentice.repository.ContractRepository;
import app.rentice.repository.RepoCustomer;
import jakarta.servlet.http.HttpServletResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import app.rentice.model.Invoice;
import app.rentice.repository.InvoiceRepository;

@Service
public class InvoiceServiceImpl implements InvoiceService {
	public static final int SEARCH_RESULT_PER_PAGE = 10;
	@Autowired
	private InvoiceRepository invoiceRepository;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private ContractRepository contractRepository;
	@Autowired
	private RepoCustomer customerRepository;

	@Autowired
	private InvoiceExportToExcelService invoiceExportToExcelService;
	@Autowired
	private InvoiceExportToPdfService invoiceExportToPdfService;

	@Override
	public List<Invoice> findAllInvoice()
	{
		return invoiceRepository.findAll();
	}

	@Override
	public Invoice saveInvoice(InvoiceDto invoiceDto)
	{
		Contract contract = contractRepository.findByIdContract(invoiceDto.getIdContract());
		Invoice invoice = toEntity(invoiceDto);
		invoice.setContract(contract);
		invoice.setCustomer(contract.getCustomer());
		return invoiceRepository.save(invoice);
	}

	@Override
	public Invoice updateInvoice(Invoice invoice)
	{
		return invoiceRepository.save(invoice);
	}

	@Override
	public String deleteInvoiceById(Long idInvoice)
	{
		invoiceRepository.deleteById(idInvoice);
		return "Invoice deleted succesfully";
	}

	@Override
	public Optional<Invoice> findById(Long id)
	{
		return invoiceRepository.findById(id);
	}

	@Override
	public Page<Invoice> getInvoicesWithPaginationAndSorting(int page, int size )
	{
		PageRequest pageRequest = PageRequest.of(page, size, Sort.by("dateOfIssue").descending());
		return invoiceRepository.findAll(pageRequest);
	}

	@Override
	public Long countInvoices() {
		return invoiceRepository.count();
	}

	@Override
	public List<Invoice> findInvoicesByidContract(Long idContract) {
		return invoiceRepository.findInvoicesByidContract(idContract);
	}

	@Override
	public List<Invoice> findInvoicesByContractAndCustomer(Long idContract, Long idCustomer) {

		return invoiceRepository.findInvoicesByContractAndCustomer(idContract,idCustomer);
	}

	@Override
	public List<Invoice> searchInvoices(String keyword, Long idContract, Long idCustomer) {
		return invoiceRepository.searchInvoices("%"+keyword+"%", idContract, idCustomer);
	}

	@Override
	public Long getSales() {
		return invoiceRepository.getSales();
	}

	@Override
	public List<Long> getSalesByYear(String[] years) {
		List<Long> sales = new ArrayList<>();

		for(String year : years) {
			sales.add(invoiceRepository.getSalesByYear(year));
		}
		return sales;
	}


	@Override
	public void exportToPdfByContract(HttpServletResponse response, Long idContract, Long idCustomer) throws IOException {
		List<Invoice> data = invoiceRepository.findInvoicesByidContract(idContract);
		Contract contract = contractRepository.findByIdContract(idContract);
		Customer customer = contract.getCustomer();
		invoiceExportToPdfService.exportToPDFByContract(response, data, customer.getNomeEnte(),contract.rifContratto);
	}

	@Override
	public void exportToExcelByContract(HttpServletResponse response, Long idContract, Long idCustomer) throws IOException {

		List<Invoice> data = invoiceRepository.findInvoicesByidContract(idContract);
		Contract contract = contractRepository.findByIdContract(idContract);
		Customer customer = contract.getCustomer();
		invoiceExportToExcelService.exportToExcelByContract(response, data, customer.getNomeEnte(),contract.rifContratto);

	}


	public Invoice toEntity(InvoiceDto invoiceDto){
		return modelMapper.map(invoiceDto, Invoice.class);
	}
}