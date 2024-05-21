package app.rentice.repository;

import app.rentice.model.SAL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SALRepository extends JpaRepository<SAL,Long> {

    @Query(nativeQuery = true, value = "SELECT * from sal WHERE id_contract = :contract")
    List<SAL> findSALByContract(@Param("contract") Long contract);
    @Query(nativeQuery = true, value = "SELECT * FROM sal WHERE id_sal = :idSAL")
    SAL findSALById(@Param("idSAL") Long idSal);

}
