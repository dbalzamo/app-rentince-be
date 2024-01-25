package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.WpsStep;


@Repository
public interface RepoWpsStep extends JpaRepository<WpsStep, Integer>{

}