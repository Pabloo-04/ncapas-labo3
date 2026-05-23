package com.app.lab3.services.impl;

import com.app.lab3.domain.dto.request.specimen.CreateSpecimenRequest;
import com.app.lab3.domain.dto.response.PageableResponse;
import com.app.lab3.domain.dto.response.SpecimenResponse;
import com.app.lab3.domain.dto.request.specimen.UpdateSpecimenRequest;

import java.util.List;
import java.util.UUID;


public interface SpecimenService {
    SpecimenResponse createSpecimen(CreateSpecimenRequest request);
    PageableResponse<SpecimenResponse>getAllSpecimens(int page, int size, String sortBy, String sortOrder);
    SpecimenResponse getSpecimenById(UUID id);
    SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request);
}
