package com.example.buddycab.service;

import com.example.buddycab.dto.request.CabRequest;
import com.example.buddycab.dto.response.CabResponse;
import com.example.buddycab.exceptions.DriverNotFoundException;
import com.example.buddycab.model.Cab;
import com.example.buddycab.model.Driver;
import com.example.buddycab.repository.DriverRepository;
import com.example.buddycab.transformers.CabTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CabService {

    @Autowired
    DriverRepository driverRepository;


    public CabResponse registerCab(CabRequest cabRequest, int driverID) {

        Optional<Driver> optionalDriver=driverRepository.findById(driverID);
        if(optionalDriver.isEmpty()){
            throw new DriverNotFoundException("Invalid driver");
        }
        Driver driver=optionalDriver.get();
        if(driver.getCab()!=null){
            throw new IllegalStateException("Driver already assigned");
        }
        Cab cab= CabTransformer.cabrequestToCab(cabRequest);
        driver.setCab(cab);
        Driver savedDriver=driverRepository.save(driver);
        return CabTransformer.cabToCabResponse(savedDriver.getCab(),savedDriver);


    }
}
