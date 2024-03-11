package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Contract;
import app.rentice.repository.ContractRepository;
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
	public List<Invoice> searchInvoices(String keyword) {
		return invoiceRepository.searchInvoices("*"+keyword +"*");
	}


	public Invoice toEntity(InvoiceDto invoiceDto){
		return modelMapper.map(invoiceDto, Invoice.class);
	}
}