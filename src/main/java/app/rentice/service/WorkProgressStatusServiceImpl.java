package app.rentice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.WorkProgressStatuts;
import app.rentice.repository.WorkProgressStatusRepository;

@Service
public class WorkProgressStatusServiceImpl implements WorkProgressStatusService {

	@Autowired
	private WorkProgressStatusRepository workProgressStatusRepository;
	
	@Override
	public List<WorkProgressStatuts> findAllWps()
	{
		return workProgressStatusRepository.findAll();
	}

	@Override
	public WorkProgressStatuts saveWps(WorkProgressStatuts workProgressStatuts)
	{
		return workProgressStatusRepository.save(workProgressStatuts);
	}

	@Override
	public WorkProgressStatuts updateWps(WorkProgressStatuts workProgressStatuts)
	{
		return workProgressStatusRepository.save(workProgressStatuts);
	}

	@Override
	public String deleteWpsById(Integer wpsId)
	{
		workProgressStatusRepository.deleteById(wpsId);
		return "Wps deleted succesfully";
	}

	@Override
	public Optional<WorkProgressStatuts> findById(Integer id) {
		return workProgressStatusRepository.findById(id);
	}

}
