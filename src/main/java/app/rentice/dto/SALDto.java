package app.rentice.dto;

import app.rentice.model.Contract;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class SALDto {

    private Long idSAL;

    private String project_name;

    private String accounting_period;

    private int wornout_days;

    private Long applied_rate;

    private Long totalSAL;

    private Long idContract;

}
