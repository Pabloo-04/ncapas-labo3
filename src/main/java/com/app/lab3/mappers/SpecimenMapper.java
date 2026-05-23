package com.app.lab3.mappers;

import com.app.lab3.domain.dto.request.specimen.CreateSpecimenRequest;
import com.app.lab3.domain.dto.response.SpecimenResponse;
import com.app.lab3.domain.dto.request.specimen.UpdateSpecimenRequest;
import com.app.lab3.domain.entities.Specimen;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SpecimenMapper {

    public Specimen toEntityCreate(CreateSpecimenRequest request) {
        return Specimen.builder()
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntityUpdate(UpdateSpecimenRequest request, UUID id) {
        return Specimen.builder()
                .id(id)
                .name(request.getName())
                .region(request.getRegion())
                .dangerLevel(request.getDangerLevel())
                .isFriendly(request.getIsFriendly())
                .build();
    }

    public Specimen toEntity(CreateSpecimenRequest createSpecimenRequest){
        return Specimen.builder()
                .name(createSpecimenRequest.getName())
                .region(createSpecimenRequest.getRegion())
                .dangerLevel(createSpecimenRequest.getDangerLevel())
                .isFriendly(createSpecimenRequest.getIsFriendly()).build();
    }
    public SpecimenResponse toDto(Specimen specimen) {
        return SpecimenResponse.builder()
                .id(specimen.getId())
                .name(specimen.getName())
                .region(specimen.getRegion())
                .dangerLevel(specimen.getDangerLevel())
                .isFriendly(specimen.getIsFriendly())
                .build();
    }


    public Page<SpecimenResponse> toDtoList(Page<Specimen> specimens) {
        return specimens
                .map(this::toDto);
    }



}