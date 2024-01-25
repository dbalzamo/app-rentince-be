package app.rentice.service;

import java.util.List;

import app.rentice.model.Invoice;

public interface InvoiceService
{
	public List<Invoice> findAllInvoice();
	
	public Invoice saveInvoice(Invoice invoice);
	
	public Invoice updateInvoice(Invoice invoice);
	
	public String deleteInvoiceById(Long idInvoice);
}
