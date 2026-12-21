package com.example.buddycab.controller;

import com.example.buddycab.Enum.Gender;
import com.example.buddycab.dto.request.DriverRequest;
import com.example.buddycab.dto.response.DriverResponse;
import com.example.buddycab.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {
    @Autowired
      DriverService driverService;

    @PostMapping("/add")
    public DriverResponse addDriver(@RequestBody DriverRequest driverRequest){
        return driverService.addDriver(driverRequest);
    }

    @GetMapping("/get-driver-id/{id}")
    public DriverResponse getDriver(@PathVariable int id) throws Exception {
        return driverService.getDriver(id);
    }
    @GetMapping("/get-driver-by-gender")
    public List<DriverResponse> getDriverByGender(@RequestParam("gender") Gender gender) throws Exception {
        return driverService.getDriverByGender(gender);
    }

}
