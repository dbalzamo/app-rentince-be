package app.rentice.service;

import app.rentice.dto.ActivityDto;
import app.rentice.dto.SALDto;
import app.rentice.model.Activity;
import app.rentice.model.SAL;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityService{

    public List<Activity> findAllActivity();
    public Activity saveActivity(ActivityDto activityDto);

    public Activity updateActivity(Activity sal);

    public String deleteActivityById(Long idActivity);

    List<Activity> findActivityBySAL(Long idSAL);

    Activity findActivityById(Long idActivity);

}
