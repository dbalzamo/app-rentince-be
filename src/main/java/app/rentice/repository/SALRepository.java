package app.rentice.repository;

import app.rentice.model.SAL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SALRepository extends JpaRepository<SAL,Long> {

    @Query(nativeQuery = true, value = "SELECT * from sal WHERE contract = :idContract")
    List<SAL> findSALByContract(@Param("idContract") Long idContract);
    @Query(nativeQuery = true, value = "SELECT * FROM sal WHERE idsal = :idSAL")
    SAL findSALById(@Param("idSAL") Long idSal);

}
