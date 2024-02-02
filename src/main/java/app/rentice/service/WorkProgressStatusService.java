package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.model.WorkProgressStatuts;

public interface WorkProgressStatusService {

	public List<WorkProgressStatuts> findAllWps();
	
	public WorkProgressStatuts saveWps(WorkProgressStatuts workProgressStatuts);
	
	public WorkProgressStatuts updateWps(WorkProgressStatuts workProgressStatuts);
	
	public String deleteWpsById(Integer wpsId);
	
	public Optional<WorkProgressStatuts> findById(Integer id);
}
