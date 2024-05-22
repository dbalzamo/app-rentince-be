package app.rentice.service;

import app.rentice.dto.ActivityDto;
import app.rentice.model.Activity;
import app.rentice.model.SAL;
import app.rentice.repository.ActivityRepository;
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
    ActivityRepository activityRepository;

    @Override
    public List<Activity> findAllActivity() {
        return activityRepository.findAll();
    }

    @Override
    public Activity saveActivity(ActivityDto activityDto) {
        SAL sal = salService.findSALById(activityDto.getIdSal());
        Activity activity = toEntity(activityDto);
        activity.setSal(sal);
        return activityRepository.save(activity);
    }

    @Override
    public Activity updateActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    @Override
    public String deleteActivityById(Long idActivity) {
        activityRepository.deleteById(idActivity);
        return "Activity removed successfully";
    }

    @Override
    public List<Activity> findActivityBySAL(Long idSAL) {
        return activityRepository.findActivityBySAL(idSAL);
    }

    @Override
    public Activity findActivityById(Long idActivity) {
        return activityRepository.findActivityById(idActivity);
    }

    public Activity toEntity(ActivityDto activityDto){
        return modelMapper.map(activityDto, Activity.class);
    }
}
