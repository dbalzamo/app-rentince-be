package app.rentice.dto;

import app.rentice.model.SAL;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class ActivityDto {

    private Long idActivity;

    private String name;

    private String description;

    private String cost;

    private Long idSal;
}
