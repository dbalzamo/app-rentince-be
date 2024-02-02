package app.rentice.service;

import java.util.List;

import app.rentice.model.WpsStep;


public interface WpsStepService {

	public WpsStep findWpsStepById(Integer idWpsStep);
	
	public String saveWpsStep(WpsStep wpsStep);
	
	public String updateWpsStep(WpsStep wpsStep);
	
	public String deleteWpsStep(Integer id);
	
	public List<WpsStep> findAllWpsStep();
	
}