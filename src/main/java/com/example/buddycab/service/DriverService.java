package com.example.buddycab.service;

import com.example.buddycab.Enum.Gender;
import com.example.buddycab.dto.request.DriverRequest;
import com.example.buddycab.dto.response.DriverResponse;
import com.example.buddycab.exceptions.DriverNotFoundException;
import com.example.buddycab.model.Driver;
import com.example.buddycab.repository.DriverRepository;
import com.example.buddycab.transformers.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.*;
import java.util.Optional;

@Service

public class DriverService {

    @Autowired
    DriverRepository driverRepository;





    public DriverResponse addDriver(DriverRequest driverRequest) {
        Driver driver= DriverTransformer.driverRequestToDriver(driverRequest);
         Driver savedDriver= driverRepository.save(driver);
        return DriverTransformer.driverToDriverResponse(savedDriver);
    }

    public DriverResponse getDriver(int id) throws Exception {
        Optional<Driver> driver=driverRepository.findById(id);
        if(driver.isEmpty()){
            throw new DriverNotFoundException("Driver Not Found");
        }
        Driver savedDriver=driver.get();
        return DriverTransformer.driverToDriverResponse(savedDriver);
    }

    public List<DriverResponse> getDriverByGender(Gender gender) {
        List<Driver> driver=driverRepository.findByGender(gender);
        List<DriverResponse> driverResponses=new ArrayList<>();
        for(Driver d:driver){
            driverResponses.add(DriverTransformer.driverToDriverResponse(d));

        }
        return driverResponses;
    }
}
