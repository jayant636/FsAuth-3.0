package com.example.FullStackAuthApplication.controller;

import com.example.FullStackAuthApplication.dto.PatientDto;
import com.example.FullStackAuthApplication.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<List<PatientDto>> getAllPatient(){
        List<PatientDto> patientDtoList = patientService.getAllPatients();
        return ResponseEntity.ok(patientDtoList);
    }

    @GetMapping(path = "/{patientId}")
    public ResponseEntity<Optional<PatientDto>> getPatientById(@PathVariable Long patientId){
        Optional<PatientDto> patientDto = patientService.getPatientById(patientId);
        return ResponseEntity.ok(patientDto);
    }

    @PostMapping
    public ResponseEntity<PatientDto> createNewPatient(@RequestBody @Valid PatientDto patientDto){
        PatientDto patientDto1 = patientService.createNewPatient(patientDto);
        return new ResponseEntity<>(patientDto,HttpStatus.CREATED);
    }

    @PutMapping(path = "/{patientId}")
    public ResponseEntity<PatientDto> updatePatient(@PathVariable Long patientId ,@RequestBody PatientDto patientDto){
        PatientDto patientDto1 = patientService.updatePatient(patientId,patientDto);
        return ResponseEntity.ok(patientDto1);
    }



}
