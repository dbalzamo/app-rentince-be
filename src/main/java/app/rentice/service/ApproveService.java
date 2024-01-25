package app.rentice.service;

import java.util.List;
import app.rentice.model.Approve;

public interface ApproveService {
	
	public String saveApprove(Approve approve);
	
	public String updateApprove(Approve approve);

	public String deleteApprove(Long id);
	
	public List<Approve> findAllApproves();
}