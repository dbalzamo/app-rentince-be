package app.rentice.repository;

import app.rentice.model.Activity;
import app.rentice.model.SAL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity,Long> {
    @Query(nativeQuery = true, value = "SELECT * from activity WHERE id_sal = :sal")
    List<Activity> findActivityBySAL(@Param("sal") Long sal);
    @Query(nativeQuery = true, value = "SELECT * FROM sal WHERE id_activity = :idActivity")
    Activity findActivityById(@Param("idActivity") Long idActivity);


}
