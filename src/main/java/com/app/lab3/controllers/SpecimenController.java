package com.app.lab3.controllers;

import com.app.lab3.domain.dto.request.specimen.CreateSpecimenRequest;
import com.app.lab3.domain.dto.request.specimen.UpdateSpecimenRequest;
import com.app.lab3.domain.dto.response.GeneralResponse;
import com.app.lab3.domain.dto.response.SpecimenResponse;
import com.app.lab3.services.impl.SpecimenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/specimens")
@RequiredArgsConstructor
public class SpecimenController {

    private final SpecimenService specimenService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createSpecimen(
            HttpServletRequest request,
            @Valid @RequestBody CreateSpecimenRequest body
    ) {

        SpecimenResponse response = specimenService.createSpecimen(body);

        return buildResponse(request,"Specimen created.", HttpStatus.CREATED, response);
    }


    @GetMapping
    public ResponseEntity<GeneralResponse> getAllSpecimens(
            HttpServletRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortOrder
    ) {

        return buildResponse(
                request,
                "Specimens were found",
                HttpStatus.OK,
                specimenService.getAllSpecimens(page, size, sortBy, sortOrder)
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getSpecimenById(
            HttpServletRequest request,
            @PathVariable UUID id
    ) {
        return buildResponse(request, "Specimen with " + id.toString() + " was found"
        ,HttpStatus.OK,
                specimenService.getSpecimenById(id)
                );

    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateSpecimen(
            HttpServletRequest request,
            @PathVariable UUID id,
            @Valid @RequestBody UpdateSpecimenRequest body
    ) {
        return  buildResponse(request,"Specimen updated",HttpStatus.OK,specimenService.updateSpecimen(id,body));

    }

    private ResponseEntity<GeneralResponse> buildResponse(
            HttpServletRequest request,
            String message,
            HttpStatus status,
            Object data
    ) {

        GeneralResponse response = GeneralResponse.builder()
                .uri(request.getRequestURI())
                .message(message)
                .status(status.value())
                .time(LocalDateTime.now())
                .data(data)
                .build();

        return ResponseEntity.status(status).body(response);
    }
}