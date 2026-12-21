package com.example.buddycab.transformers;

import com.example.buddycab.dto.request.CabRequest;
import com.example.buddycab.dto.response.CabResponse;
import com.example.buddycab.model.Cab;
import com.example.buddycab.model.Driver;

public class CabTransformer {

    public static Cab cabrequestToCab(CabRequest cabRequest) {
        return Cab.builder()
                .cabNumber(cabRequest.getCabNumber())
                .cabModel(cabRequest.getCabModel())
                .perKmRate(cabRequest.getPerKmRate()).
                available(true).
                build();
    }

    public static CabResponse cabToCabResponse(Cab cab, Driver driver) {
        return CabResponse.builder()
                .cabNumber(cab.getCabNumber())
                .cabModel(cab.getCabModel())
                .perKmRate(cab.getPerKmRate())
                .available(cab.isAvailable())
                .driver(DriverTransformer.driverToDriverResponse(driver))
                .build();

    }
}
