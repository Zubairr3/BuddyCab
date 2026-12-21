package com.example.buddycab.controller;

import com.example.buddycab.dto.request.BookingRequest;
import com.example.buddycab.dto.response.BookingResponse;
import com.example.buddycab.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;

    @PostMapping("/add/customer/{cId}")
    public BookingResponse bookCab(@RequestBody BookingRequest bookingRequest, @PathVariable("cId") int cId) {
        return bookingService.bookCab(bookingRequest,cId);
    }

}
