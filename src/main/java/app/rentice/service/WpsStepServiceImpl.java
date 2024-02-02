package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.WpsStep;
import app.rentice.repository.RepoWpsStep;


@Service
public class WpsStepServiceImpl implements WpsStepService{

	
	@Autowired
	private RepoWpsStep repoWpsStep;

	@Override
	public String saveWpsStep(WpsStep wpsStep) {
		repoWpsStep.save(wpsStep);
		return "Insert wps step successfully.";
	}

	@Override
	public String updateWpsStep(WpsStep wpsStep) {
		repoWpsStep.save(wpsStep);
		return "Updated wps step successfully.";
	}

	@Override
	public String deleteWpsStep(Integer id) {
		repoWpsStep.deleteById(id);
		return "Deleted wps step successfully.";
	}

	@Override
	public List<WpsStep> findAllWpsStep() {
		return repoWpsStep.findAll();
	}

	@Override
	public WpsStep findWpsStepById(Integer idWpsStep) {
		// TODO Auto-generated method stub
		return repoWpsStep.findById(idWpsStep).orElse(null);
	}
	
	
}
