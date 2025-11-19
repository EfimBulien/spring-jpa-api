package com.example.catsspringapi.controller;

import com.example.catsspringapi.dto.UpdateOwnerDto;
import com.example.catsspringapi.domain.Owner;
import com.example.catsspringapi.mapper.OwnerMapper;
import com.example.catsspringapi.service.OwnerService;
import com.example.catsspringapi.dto.CreateOwnerDto;
import com.example.catsspringapi.dto.OwnerDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import static com.example.catsspringapi.spec.OwnerSpecification.getOwnerComparator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/owners")
@Tag(name = "Владельцы", description = "Операции с владельцами питомцев")
public class OwnerController {
    private final OwnerService ownerService;
    private final OwnerMapper mapper;

    @Operation(summary = "Получить всех владельцев")
    @GetMapping
    public List<OwnerDto> getAllOwners() {
        return mapper.toDtoList(ownerService.findAll());
    }

    @Operation(summary = "Получить владельца по ID")
    @GetMapping("/{id}")
    public ResponseEntity<OwnerDto> getOwnerById(@PathVariable Long id) {
        return ownerService.findById(id)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Создать владельца",
            description = "Создаёт нового владельца и возвращает данные с присвоенным ID"
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OwnerDto createOwner(@Valid @RequestBody CreateOwnerDto dto) {
        Owner saved = ownerService.create(mapper.fromCreateDto(dto));
        return mapper.toDto(saved);
    }

    @Operation(summary = "Обновить владельца")
    @PutMapping("/{id}")
    public ResponseEntity<OwnerDto> updateOwner(
            @PathVariable Long id,
            @Valid @RequestBody OwnerDto dto
    ) {
        try {
            Owner updated = ownerService.update(id, mapper.fromDto(id, dto));
            return ResponseEntity.ok(mapper.toDto(updated));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Частично обновить владельца (PATCH)")
    @PatchMapping("/{id}")
    public ResponseEntity<OwnerDto> patchOwner(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOwnerDto dto
    ) {
        try {
            Owner updated = ownerService.patch(id, dto);
            return ResponseEntity.ok(mapper.toDto(updated));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Удалить владельца")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOwner(@PathVariable Long id) {
        ownerService.delete(id);
    }

    @Operation(summary = "Массово удалить владельцев по списку ID")
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOwnersByIds(@RequestBody List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            ownerService.deleteAllById(ids);
        }
    }

    @Operation(summary = "Получить всех владельцев с фильтрацией и сортировкой")
    @GetMapping("/search")
    public List<OwnerDto> getAllOwners(
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String address,
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "asc") String sortOrder
    ) {
        List<Owner> filtered = ownerService.findAll().stream()
                .filter(owner -> fullName == null || fullName.isBlank() ||
                        owner.getFullName().toLowerCase().contains(fullName.toLowerCase()))
                .filter(owner -> phone == null || phone.isBlank() ||
                        owner.getPhone().contains(phone))
                .filter(owner -> email == null || email.isBlank() ||
                        owner.getEmail().toLowerCase().contains(email.toLowerCase()))
                .filter(owner -> address == null || address.isBlank() ||
                        owner.getAddress() != null &&
                                owner.getAddress().toLowerCase().contains(address.toLowerCase()))
                .toList();

        return filtered.stream()
                .sorted(getOwnerComparator(sortField, sortOrder))
                .map(mapper::toDto)
                .toList();
    }
}
