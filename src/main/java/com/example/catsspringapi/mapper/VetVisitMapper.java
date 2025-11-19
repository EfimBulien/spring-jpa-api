package com.example.catsspringapi.mapper;

import com.example.catsspringapi.dto.VetVisitDto;
import com.example.catsspringapi.domain.VetVisit;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VetVisitMapper {

    public List<VetVisitDto> toDtoList(@NotNull List<VetVisit> all) {
        return all.stream()
                .map(this::toDto)
                .toList();
    }

    public VetVisitDto toDto(VetVisit vetVisit) {
        return new VetVisitDto(
                vetVisit.getId(),
                vetVisit.getCat().getId(),
                vetVisit.getVet().getId(),
                vetVisit.getVisitDate(),
                vetVisit.getDiagnosis(),
                vetVisit.getTreatment(),
                vetVisit.getCost()
        );
    }
}
