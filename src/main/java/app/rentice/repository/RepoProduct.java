package app.rentice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.rentice.model.Product;


@Repository
public interface RepoProduct extends JpaRepository<Product, Long> {

}