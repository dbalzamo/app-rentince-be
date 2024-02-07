package app.rentice.dto;

import app.rentice.model.Invoice;
import lombok.Data;

@Data
public class ProductDto
{
    private Long productId;

    private String productName;

    private String description;

    private int itemAmount;

    private double unitCost;

    private double totalAmount;

    private Invoice invoice;
}