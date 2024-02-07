package app.rentice.dto;

import app.rentice.model.WorkProgressStatuts;

import lombok.Data;

@Data
public class WpsStepDto
{
    private Integer id;

    private String description;

    private WorkProgressStatuts wps;
}