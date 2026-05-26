package com.example.FullStackAuthApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientDto {

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private Integer age;

    private String gender;

    private String bloodGroup;

    private LocalDate dateOfBirth;

    private String address;

    private String disease;

    private String medicalHistory;
}
