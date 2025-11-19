package com.example.catsspringapi.controller;

import com.example.catsspringapi.dto.CatDto;
import com.example.catsspringapi.dto.VetVisitDto;
import com.example.catsspringapi.mapper.VetVisitMapper;
import com.example.catsspringapi.service.VetVisitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/vet-visits")
@Tag(name = "Посещения", description = "Операции с посещениями ветеренаров")
class VetVisitController {
    private final VetVisitService vetVisitService;
    private final VetVisitMapper mapper;

    @GetMapping
    @Operation(summary = "Получить все посещения")
    public List<VetVisitDto> getAll() {
        return mapper.toDtoList(vetVisitService.findAll());
    }

    @Operation(summary = "Получить посещение по ID")
    @GetMapping("/{id}")
    public ResponseEntity<VetVisitDto> getCatById(@PathVariable Long id) {
        return vetVisitService.findById(id)
                .map(vetVisit -> ResponseEntity.ok(new VetVisitDto(
                        vetVisit.getId(),
                        vetVisit.getCat().getId(),
                        vetVisit.getVet().getId(),
                        vetVisit.getVisitDate(),
                        vetVisit.getDiagnosis(),
                        vetVisit.getDiagnosis(),
                        vetVisit.getCost()
                )))
                .orElse(ResponseEntity.notFound().build());
    }
}
