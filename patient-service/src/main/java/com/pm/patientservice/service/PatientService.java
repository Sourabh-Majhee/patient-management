package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.exception.EmailAreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    // this pattern is dependency injection
    // makes our code modular & easier to test
    private PatientRepository patientRepository;

    // PatientService constructor
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    // ----------------------------------------------------- //

    public List<PatientResponseDTO> getPatient(){

        // This will return a list of patient
        List<Patient> patients = patientRepository.findAll();

        /*
        List<PatientResponseDTO> patientResponseDTOs =
                patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList();

        This line converts a list of Patient database entities into a list of
        PatientResponseDTO objects using the Java Stream API. It is a standard
        pattern in Spring Boot applications to separate internal database models
        from the data sent out via an API.

        Step-by-Step Breakdown

        • List<PatientResponseDTO> patientResponseDTOs =:
            Declares the final variable that will hold the converted list of
            Data Transfer Objects (DTOs).
        • patients.stream():
            Takes your original patients list and opens a data pipeline
            (a Stream) so you can process the elements one by one.
        • .map(patient -> PatientMapper.toDTO(patient)):
            Transforms every item in the stream. For each patient object passing
            through, it calls the helper method PatientMapper.toDTO() to extract
            and copy only the safe, required fields into a new PatientResponseDTO.
        • .toList():
            Closes the stream pipeline and collects all the newly created
            PatientResponseDTO objects back into an unmodifiable List
            (introduced in Java 16).

         */

        // lamda function replaced here by method reference
        // patient -> PatientMapper.toDTO(patient) == PatientMapper::toDTO

        // we have used inline variable to remove all those fluffy code
        return patients.stream().map(PatientMapper::toDTO).toList();
    }


    // method to create a patient
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){

        // if email already exits this error is going to appear
        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())){
            throw new EmailAreadyExistsException("A patient with this email already exits" +
                    patientRequestDTO.getEmail());
        }


        Patient newPatient = patientRepository.save(
                PatientMapper.toModel(patientRequestDTO)
        );
        return PatientMapper.toDTO(newPatient);
    }

    // method to update a patient
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO){

        Patient patient = patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("Patient not found with ID : " + id));

        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())){
            throw new EmailAreadyExistsException("A patient with this email already exits" +
                    patientRequestDTO.getEmail());
        }

        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));

        patientRepository.save(patient);
        return PatientMapper.toDTO(patient);


    }


}
