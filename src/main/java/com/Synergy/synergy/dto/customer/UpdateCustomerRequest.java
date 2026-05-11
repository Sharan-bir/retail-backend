package com.Synergy.synergy.dto.customer;

import com.Synergy.synergy.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateCustomerRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String address;

    private String city;

    private String country;

    private Gender gender;

    private Boolean isActive;

    private LocalDate dob;
}