package com.example.buddycab.dto.request;

import com.example.buddycab.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class CustomerRequest {
    private String name;
    private Integer age;
    private String email;

    private Gender gender;
}
