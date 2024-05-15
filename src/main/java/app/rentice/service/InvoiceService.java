package app.rentice.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Invoice;
import jakarta.servlet.http.HttpServletResponse;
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

	List<Invoice> findInvoicesByContractAndCustomer(Long idContract, Long idCustomer);

	public List<Invoice> searchInvoices(String keyword, Long idContract, Long idCustomer);

	public Long getSales();
	public List<Long> getSalesByYear(String[] years);

	public void exportToPdfByContract(HttpServletResponse response, Long idContract, Long idCustomer) throws IOException;

	public void exportToExcelByContract(HttpServletResponse response, Long idContract, Long idCustomer) throws IOException;
}
