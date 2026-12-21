package com.example.buddycab.service;

import com.example.buddycab.dto.request.BookingRequest;
import com.example.buddycab.dto.response.BookingResponse;
import com.example.buddycab.exceptions.CabNotAvailableException;
import com.example.buddycab.exceptions.CustomerNotFoundException;
import com.example.buddycab.exceptions.DriverNotFoundException;
import com.example.buddycab.model.Booking;
import com.example.buddycab.model.Cab;
import com.example.buddycab.model.Customer;
import com.example.buddycab.model.Driver;
import com.example.buddycab.repository.BookingRepository;
import com.example.buddycab.repository.CabRepository;
import com.example.buddycab.repository.CustomerRepository;
import com.example.buddycab.repository.DriverRepository;
import com.example.buddycab.transformers.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CabRepository cabRepository;

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    JavaMailSender javaMailSender;

    @Value("${buddycab.mail.from:}")
    private String mailFrom;

    public BookingResponse bookCab(BookingRequest bookingRequest, int cId) {
        Optional<Customer> customer = customerRepository.findById(cId);
        if(customer.isEmpty()){
            throw new CustomerNotFoundException("Customer not found");

        }
        Customer customer1=customer.get();
        Cab available=cabRepository.getAvailableCabRandomly();

        if(available==null){
            throw new CabNotAvailableException("Sorry Cab Not Available");
        }

        Driver driver=driverRepository.getDriverById(available.getId());
        if(driver==null){
            throw new DriverNotFoundException("No driver assigned to cab");
        }

        Booking booking= BookingTransformer.bookingRequestToBooking(bookingRequest,available.getPerKmRate());
        Booking savedBooking=bookingRepository.save(booking);

        available.setAvailable(false);
        customer1.getBookings().add(savedBooking);

        driver.getBookings().add(savedBooking);
       customerRepository.save(customer1);
        cabRepository.save(available);
        driverRepository.save(driver);

        if (mailFrom != null && !mailFrom.isBlank()) {
            sendEmail(customer1);
        }
        return BookingTransformer.bookingToBookingResponse(savedBooking,customer1,available,driver);
    }
    private void sendEmail(Customer customer){
        String text="congrats!! "+customer.getName()+" has been booked!";
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setFrom(mailFrom);
        simpleMailMessage.setTo(customer.getEmail());
        simpleMailMessage.setSubject("Your Booking Details");
        simpleMailMessage.setText(text);
        javaMailSender.send(simpleMailMessage);
    }
}
