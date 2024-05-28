package app.rentice.service;

import app.rentice.dto.SALDto;
import app.rentice.model.Invoice;
import app.rentice.model.SAL;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SALService {

    List<SAL> findAllSAL();
    public SAL saveSAL(SALDto salDto);

    public SAL updateSAL(SAL sal);

    public String deleteSALById(Long idSAL);

    List<SAL> findSALByContract(Long idContract);

    SAL findSALById(Long idSal);

    double getTotalSal(Long idSAL);

}
