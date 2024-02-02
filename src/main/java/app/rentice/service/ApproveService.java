package app.rentice.service;

import java.util.List;
import java.util.Optional;

import app.rentice.model.Approve;

public interface ApproveService {
	
	public Approve saveApprove(Approve approve);
	
	public Approve updateApprove(Approve approve);

	public String deleteApprove(Long id);
	
	public List<Approve> findAllApproves();
	
	public Optional<Approve> findById(Long id);
}