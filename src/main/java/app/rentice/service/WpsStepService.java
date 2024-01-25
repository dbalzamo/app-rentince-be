package app.rentice.service;

import java.util.List;

import app.rentice.model.WpsStep;


public interface WpsStepService {

	public String saveWpsStep(WpsStep wpsStep);
	
	public String updateWpsStep(WpsStep wpsStep);
	
	public String deleteWpsStep(Integer id);
	
	public List<WpsStep> findAllWpsStep();
	
}