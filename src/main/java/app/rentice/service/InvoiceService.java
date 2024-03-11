package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Invoice;
import org.springframework.data.domain.Page;

public interface InvoiceService
{
	public List<Invoice> findAllInvoice();
	
	public Invoice saveInvoice(InvoiceDto invoiceDto);
	
	public Invoice updateInvoice(Invoice invoice);
	
	public String deleteInvoiceById(Long idInvoice);
	
	public Optional<Invoice> findById(Long id);

	public Page<Invoice> getInvoicesWithPaginationAndSorting(int page, int size );

	public Long countInvoices();

	public List<Invoice> findInvoicesByidContract(Long idContract);

	public List<Invoice> searchInvoices(String keyword);
}
