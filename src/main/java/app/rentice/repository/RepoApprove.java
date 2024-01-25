package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.Approve;


@Repository
public interface RepoApprove extends JpaRepository<Approve, Long>{

}