package app.rentice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.Invoice;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>, PagingAndSortingRepository<Invoice, Long>
{
	@Query(nativeQuery = true, value = "SELECT * from invoices where id_contract = ?")
	List<Invoice> findInvoicesByidContract(Long idContract);


}