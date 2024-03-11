package app.rentice.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import app.rentice.model.Invoice;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>, PagingAndSortingRepository<Invoice, Long>
{
	@Query(nativeQuery = true, value = "SELECT * from invoices where id_contract = ?")
	List<Invoice> findInvoicesByidContract(Long idContract);
	@Query(nativeQuery = true, value = "SELECT * from invoices WHERE MATCH (invoice_name, description, vat_number, note, method_of_payment) AGAINST ( :keyword IN BOOLEAN MODE)")
	List<Invoice> searchInvoices(@Param("keyword") String keyword);
}