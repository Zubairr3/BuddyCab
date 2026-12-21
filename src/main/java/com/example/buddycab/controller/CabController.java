package com.example.buddycab.controller;

import com.example.buddycab.dto.request.CabRequest;
import com.example.buddycab.dto.response.CabResponse;
import com.example.buddycab.service.CabService;
import com.example.buddycab.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cab")
public class CabController {

    @Autowired
    CabService cabService;

    @PostMapping("/add/cab/driver/{driver}")
    public CabResponse registerCab(@RequestBody CabRequest cabRequest,
                                 @PathVariable("driver") int driverID) {

        return cabService.registerCab(cabRequest,driverID);
    }
}
