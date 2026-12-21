package com.example.buddycab.dto.response;

import com.example.buddycab.Enum.TripStatus;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookingResponse {
    String pickup;

    String destination;

    double tripDistanceInKm;
    TripStatus tripStatus;

    double billAmount;


    Date bookedAt;


    Date lastUpdateAt;

    CustomerResponse customer;
    CabResponse cab;
}
