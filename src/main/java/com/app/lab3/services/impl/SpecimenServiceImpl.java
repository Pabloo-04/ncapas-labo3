package com.app.lab3.services.impl;

import com.app.lab3.domain.dto.request.specimen.CreateSpecimenRequest;
import com.app.lab3.domain.dto.response.PageableResponse;
import com.app.lab3.domain.dto.response.SpecimenResponse;
import com.app.lab3.domain.dto.request.specimen.UpdateSpecimenRequest;
import com.app.lab3.domain.entities.Specimen;
import com.app.lab3.exceptions.ResourceNotFoundException;
import com.app.lab3.mappers.SpecimenMapper;
import com.app.lab3.repositories.SpecimenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpecimenServiceImpl implements SpecimenService {
    private final SpecimenRepository specimenRepository;
    private final SpecimenMapper specimenMapper;

    @Override
    @Transactional
    public SpecimenResponse createSpecimen(CreateSpecimenRequest request) {
        return specimenMapper.toDto(
                specimenRepository.save(specimenMapper.toEntity(request))
        );
    }

    @Override
    public PageableResponse<SpecimenResponse> getAllSpecimens(int page, int size, String sortBy, String sortOrder){
            Sort sort = sortOrder.equalsIgnoreCase("desc") ?
                    Sort.by(sortBy).descending() :
                    Sort.by(sortBy).ascending();

            Pageable pageable = PageRequest.of(page, size, sort);
            Page<SpecimenResponse> productPage = specimenMapper.toDtoList(specimenRepository.findAll(pageable));
            if (productPage.getTotalElements() == 0)
                throw new ResourceNotFoundException("No products are registered");

            return PageableResponse.<SpecimenResponse>builder()
                    .content(productPage.getContent())
                    .page(productPage.getNumber())
                    .size(productPage.getSize())
                    .totalElements(productPage.getTotalElements())
                    .last(productPage.isLast())
                    .build();

    }

    @Override
    public SpecimenResponse getSpecimenById(UUID id) {
        return specimenMapper.toDto(specimenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specimen not found in Hyrule Records"))
        );
    }

    @Override
    @Transactional
    public SpecimenResponse updateSpecimen(UUID id, UpdateSpecimenRequest request) {
        this.getSpecimenById(id);
        return specimenMapper.toDto(specimenRepository.save(specimenMapper.toEntityUpdate(request, id)));
    }

    @Transactional
    public SpecimenResponse deleteSpecimen(UUID id) {
        SpecimenResponse existSpecimen = this.getSpecimenById(id);
        specimenRepository.deleteById(id);
        return existSpecimen;
    }
}