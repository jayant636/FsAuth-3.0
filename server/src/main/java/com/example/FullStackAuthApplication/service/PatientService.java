package com.example.FullStackAuthApplication.service;

import com.example.FullStackAuthApplication.dto.PatientDto;
import com.example.FullStackAuthApplication.entity.PatientEntity;
import com.example.FullStackAuthApplication.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public List<PatientDto> getAllPatients() {
      List<PatientEntity> patientEntities = patientRepository.findAll();
      return patientEntities.stream()
              .map(patientEntity -> modelMapper.map(patientEntity, PatientDto.class))
              .collect(Collectors.toList());
    }

    public Optional<PatientDto> getPatientById(Long patientId) {
     Optional<PatientEntity> patientEntity = patientRepository.findById(patientId);
     return patientEntity.map(patientEntity1 -> modelMapper.map(patientEntity1, PatientDto.class));
    }

    public PatientDto createNewPatient(PatientDto patientDto) {
        PatientEntity patientEntity = modelMapper.map(patientDto, PatientEntity.class);
        PatientEntity newPatient = patientRepository.save(patientEntity);
        return modelMapper.map(newPatient, PatientDto.class);
     }

    public PatientDto updatePatient(Long patientId,PatientDto patientDto) {

        boolean existingUser = patientRepository.existsById(patientId);
        if(!existingUser){
            throw new RuntimeException("User not found with this email"+patientDto.getEmail());
        }

        PatientEntity patientEntity = modelMapper.map(patientDto, PatientEntity.class);
        patientEntity.setPatientId(patientId);
        PatientEntity patientEntity1 = patientRepository.save(patientEntity);
        return modelMapper.map(patientEntity1, PatientDto.class);
    }
}
