package com.example.buddycab.transformers;

import com.example.buddycab.Enum.TripStatus;
import com.example.buddycab.dto.request.BookingRequest;
import com.example.buddycab.dto.response.BookingResponse;
import com.example.buddycab.model.Booking;
import com.example.buddycab.model.Cab;
import com.example.buddycab.model.Customer;
import com.example.buddycab.model.Driver;

public class BookingTransformer {

    public static Booking bookingRequestToBooking(BookingRequest bookingRequest,double perKmRate){
        return Booking.builder()
                .pickup(bookingRequest.getPickup())
                .destination(bookingRequest.getDestination())
                .tripDistanceInKm(bookingRequest.getTripDistanceInKm())
                .tripStatus(TripStatus.OnGoing)
                .billAmount(bookingRequest.getTripDistanceInKm()*perKmRate)
                .build();
    }
    public  static BookingResponse bookingToBookingResponse(Booking booking, Customer customer, Cab cab, Driver driver){
        return BookingResponse.builder()
                .pickup(booking.getPickup())
                .destination(booking.getDestination())
                .tripDistanceInKm(booking.getTripDistanceInKm())
                .tripStatus(booking.getTripStatus())
                .billAmount(booking.getBillAmount())
                .bookedAt(booking.getBookedAt())
                .lastUpdateAt(booking.getLastUpdateAt())
                .customer(CustomerTransformer.customerToCustomerResponse(customer))
                .cab(CabTransformer.cabToCabResponse(cab,driver))
                .build();
    }
}
