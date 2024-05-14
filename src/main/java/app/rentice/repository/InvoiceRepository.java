package app.rentice.repository;

import java.util.List;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>, PagingAndSortingRepository<Invoice, Long>
{
	@Query(nativeQuery = true, value = "SELECT * from invoices where id_contract = ?")
	List<Invoice> findInvoicesByidContract(Long idContract);
	@Query(nativeQuery = true, value = "SELECT * from invoices where id_contract = :contract AND id_customer = :customer")
	List<Invoice> findInvoicesByContractAndCustomer(@Param("contract") Long contract, @Param("customer") Long customer );

	//@Query(nativeQuery = true, value = "SELECT * from invoices WHERE MATCH (invoice_name, description, vat_number, note, method_of_payment) AGAINST ( :keyword IN BOOLEAN MODE)")
	@Query(nativeQuery = true, value = "SELECT * FROM (SELECT * FROM invoices WHERE invoices.id_contract = :idContract AND invoices.id_customer = :idCustomer) as invoicesContract WHERE " +
			"invoice_name LIKE :keyword OR " +
			"description LIKE :keyword OR " +
			"vat_number LIKE :keyword OR " +
			"note LIKE :keyword OR " +
			"method_of_payment LIKE :keyword")
	List<Invoice> searchInvoices(@Param("keyword") String keyword, @Param("idContract") Long idContract, @Param("idCustomer") Long idCustomer);

	@Query(nativeQuery = true, value = "SELECT SUM(total_invoice) as sales from invoices")
	Long getSales();

	@Query(nativeQuery = true, value = "SELECT SUM(total_invoice) as sales from invoices where year(date_of_issue) = :year")
	Long getSalesByYear(@Param("year") String year);

}