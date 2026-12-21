package com.example.buddycab.dto.response;

import jakarta.persistence.Entity;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CabResponse {
    private String cabNumber;

    private String cabModel;

    private double perKmRate;
    private  boolean available;

    private DriverResponse driver;

}
