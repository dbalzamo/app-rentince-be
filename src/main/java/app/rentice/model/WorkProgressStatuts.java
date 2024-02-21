package app.rentice.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "work_progress_status")
@Data
public class WorkProgressStatuts
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idWps;	
	
	@OneToMany(mappedBy = "wps")
	@JsonIgnore
	private List<Invoice> invoiceList;
	
	@OneToOne(mappedBy = "wps")
	private Approve approve;
	
	@OneToMany(mappedBy = "wps")
	private List<WpsStep> steps;
}
