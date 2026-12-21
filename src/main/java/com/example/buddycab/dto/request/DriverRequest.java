package com.example.buddycab.dto.request;

import com.example.buddycab.Enum.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class DriverRequest {
    private String name;
    private int age;
    private String emailId;
    private Gender gender;
}
