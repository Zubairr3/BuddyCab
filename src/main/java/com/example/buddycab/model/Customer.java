package com.example.buddycab.model;

import com.example.buddycab.Enum.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Builder


public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int customerId;
    private String name;
    private Integer age;
    @Column(unique = true,nullable = false)
    private String email;
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Builder.Default
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="customer_id")
    List<Booking> bookings=new ArrayList<>();

}
