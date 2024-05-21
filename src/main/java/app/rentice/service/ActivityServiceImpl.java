package app.rentice.service;

import app.rentice.dto.ActivityDto;
import app.rentice.model.Activity;
import app.rentice.model.SAL;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    ModelMapper modelMapper;
    @Autowired
    SALService salService;
    @Autowired
    ActivityService activityService;

    @Override
    public Activity saveActivity(ActivityDto activityDto) {
        SAL sal = salService.findSALById(activityDto.getIdSal());
        Activity activity = toEntity(activityDto);
        activity.setSal(sal);
        return activityService.saveActivity(activityDto);
    }

    @Override
    public Activity updateActivity(Activity sal) {
        return activityService.updateActivity(sal);
    }

    @Override
    public String deleteActivityById(Long idActivity) {
        return activityService.deleteActivityById(idActivity);
    }

    @Override
    public List<Activity> findActivityBySAL(Long idSAL) {
        return activityService.findActivityBySAL(idSAL);
    }

    @Override
    public Activity findActivityById(Long idActivity) {
        return activityService.findActivityById(idActivity);
    }

    public Activity toEntity(ActivityDto activityDto){
        return modelMapper.map(activityDto, Activity.class);
    }
}
