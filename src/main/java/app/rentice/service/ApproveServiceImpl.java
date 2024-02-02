package app.rentice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rentice.model.Approve;
import app.rentice.repository.RepoApprove;


@Service
public class ApproveServiceImpl implements ApproveService{

	@Autowired
	private RepoApprove repoApprove;
	
	
	@Override
	public Approve saveApprove(Approve approve) {
		return repoApprove.save(approve);
	}

	@Override
	public Approve updateApprove(Approve approve) {
		return repoApprove.save(approve);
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

	@Override
	public Optional<Approve> findById(Long id) {
		return repoApprove.findById(id);
	}

}