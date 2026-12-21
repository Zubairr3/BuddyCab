package com.example.buddycab.dto.response;

import com.example.buddycab.Enum.Gender;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder

public class CustomerResponse {
    private Integer customerId;
    private String name;
    private Integer age;
    private String email;

}
