package com.aayaniqbal.patientservice.controller;

import com.aayaniqbal.patientservice.dto.PatientRequestDTO;
import com.aayaniqbal.patientservice.dto.PatientResponseDTO;
import com.aayaniqbal.patientservice.dto.validators.CreatePatientValidationGroup;
import com.aayaniqbal.patientservice.response.ApiResponse;
import com.aayaniqbal.patientservice.service.patient.IPatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/patients")
@Tag(name = "Patient", description = "API for Managing Patients")
public class PatientController {

    private final IPatientService patientService;

    @GetMapping
    @Operation(summary = "Get All Patients")
    public ResponseEntity<ApiResponse> getAllPatients() {
        List<PatientResponseDTO> patients = patientService.getAllPatients();
        return ResponseEntity.ok().body(new ApiResponse("Success!", patients));
    }

    @PostMapping
    @Operation(summary = "Create a new Patient")
    public ResponseEntity<ApiResponse> createPatient(
            @Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO
    ) {
        PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(new ApiResponse("Success!", patientResponseDTO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a Patient")
    public ResponseEntity<ApiResponse> updatePatient(
            @PathVariable UUID id,
            @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO
    ) {
        PatientResponseDTO patientResponseDTO = patientService.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok().body(new ApiResponse("Success!", patientResponseDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Patient")
    public ResponseEntity<ApiResponse> deletePatient(
            @PathVariable UUID id
    ) {
        patientService.deletePatient(id);
        return ResponseEntity.ok().body(new ApiResponse("Success!", null));
    }
}
