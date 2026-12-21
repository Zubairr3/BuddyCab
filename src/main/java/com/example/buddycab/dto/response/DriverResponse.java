package com.example.buddycab.dto.response;

import com.example.buddycab.Enum.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class DriverResponse {
    private int id;
    private String name;
    private int age;
    private String emailId;
    private Gender gender;

}
