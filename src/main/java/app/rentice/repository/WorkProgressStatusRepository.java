package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.WorkProgressStatuts;

@Repository
public interface WorkProgressStatusRepository extends JpaRepository<WorkProgressStatuts, Integer>{

}
