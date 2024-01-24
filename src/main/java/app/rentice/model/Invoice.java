package app.rentice.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "invoices")
@Getter
@Setter
public class Invoice
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idInvoice;
	
	@Column(name = "date_of_issue", nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dateOfIssue;
	
	@Column(name = "vat_number", nullable = false)
	@Size(max = 11)
	private Integer vatNumber;
	
	@Column(name = "description", nullable = true)
	@Size(max = 255)
	private String description;
	
	@Column(name = "note", nullable = true)
	@Size(max = 100)
	private String note;
	
	@Column(name = "invoice_name", nullable = false)
	private String invoiceName;
	
	@Column(name = "taxable", nullable = false)
	private Double taxable;
	
	@Column(name = "vat_tax", nullable = false)
	private Double vatTax;
	
	@Column(name = "total_invoice", nullable = false)
	private Double totalInvoice;
	
	@Column(name = "method_of_payament", nullable = false)
	private String methodOfPayament;
	
	@ManyToOne
	@JoinColumn(name = "id_customer", referencedColumnName = "idCustomer")
	private Customer customer;
	
	@OneToOne(mappedBy = "invoice")
	private Product product;
	
	@ManyToOne
	@JoinColumn(name = "id_wps", referencedColumnName = "idWps")
	private WorkProgressStatuts wps;
	
	@ManyToOne
	@JoinColumn(name = "id_approve", referencedColumnName = "approveId")
	private Approve approve;
	
	@ManyToOne
	@JoinColumn(name = "id_contract", referencedColumnName = "idContract")
	private Contract contract;
}
