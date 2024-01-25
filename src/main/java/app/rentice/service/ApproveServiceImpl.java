package app.rentice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Approve;
import app.rentice.repository.RepoApprove;


@Service
public class ApproveServiceImpl implements ApproveService{

	@Autowired
	private RepoApprove repoApprove;
	
	
	@Override
	public String saveApprove(Approve approve) {
		repoApprove.save(approve);
		return "Insert approve successfully.";
	}

	@Override
	public String updateApprove(Approve approve) {
		repoApprove.save(approve);
		return "Updated approve successfully.";
	}

	@Override
	public String deleteApprove(Long id) {
		repoApprove.deleteById(id);
		return "Deleted approve successfully.";
	}

	@Override
	public List<Approve> findAllApproves() {
		return repoApprove.findAll();
	}

}