package com.example.buddycab.transformers;

import com.example.buddycab.dto.request.DriverRequest;
import com.example.buddycab.dto.response.DriverResponse;
import com.example.buddycab.model.Driver;

public class DriverTransformer {

    public static Driver driverRequestToDriver(DriverRequest driverRequest){

        return Driver.builder()
                .name(driverRequest.getName())
                .age(driverRequest.getAge())
                .emailId(driverRequest.getEmailId())
                .gender(driverRequest.getGender())
               .build();
    }

    public static DriverResponse driverToDriverResponse(Driver driver){
         return DriverResponse.builder()
                 .id(driver.getDriverId()).
                 name(driver.getName()).
                 age(driver.getAge())
                 .gender(driver.getGender())
                 .emailId(driver.getEmailId()).build();
    }
}
