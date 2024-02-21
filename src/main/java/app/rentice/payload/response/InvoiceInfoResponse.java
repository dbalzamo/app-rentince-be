package app.rentice.payload.response;

import app.rentice.model.Contract;
import app.rentice.model.Customer;
import app.rentice.model.Invoice;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceInfoResponse
{
    private Customer customer;
    private Contract contract;
    private Invoice invoice;
}