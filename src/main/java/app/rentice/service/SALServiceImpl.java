package app.rentice.service;

import app.rentice.dto.SALDto;
import app.rentice.model.Activity;
import app.rentice.model.Contract;
import app.rentice.model.SAL;
import app.rentice.repository.SALRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SALServiceImpl implements SALService {

    @Autowired
    SALRepository salRepository;
    @Autowired
    ActivityService activityService;

    @Autowired
    ContractService contractService;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public List<SAL> findAllSAL() {
        return salRepository.findAll();
    }

    @Override
    public SAL saveSAL(SALDto salDto) {
        Contract contract = contractService.findByIdContract(salDto.getIdContract());
        SAL sal = toEntity(salDto);
        sal.setContract(contract);
        return salRepository.save(sal);
    }

    @Override
    public SAL updateSAL(SAL sal) {
        return salRepository.save(sal);
    }

    @Override
    public String deleteSALById(Long idSAL) {
        salRepository.deleteById(idSAL);
        return "SAL removed succesfully";

    }

    @Override
    public List<SAL> findSALByContract(Long idContract) {
        return salRepository.findSALByContract(idContract);
    }


    @Override
    public SAL findSALById(Long idSal) {

        return salRepository.findSALById(idSal);

    }

    @Override
    public double getTotalSal(Long idSAL) {

        SAL sal = salRepository.findSALById(idSAL);
        List<Activity> activityList = activityService.findActivityBySAL(idSAL);
        double totalSal = 0;
        for(Activity a : activityList){
            double activityCost = Double.parseDouble(a.getCost()) * sal.getWornout_days();
            totalSal = ++activityCost;

        }
            return totalSal;

    }

    public SAL toEntity(SALDto salDto){

        return modelMapper.map(salDto,SAL.class);

    }
}
