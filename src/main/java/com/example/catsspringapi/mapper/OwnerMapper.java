package com.example.catsspringapi.mapper;

import com.example.catsspringapi.domain.Owner;
import com.example.catsspringapi.dto.CreateOwnerDto;
import com.example.catsspringapi.dto.OwnerDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OwnerMapper {

    public OwnerDto toDto(@NotNull Owner owner) {
        return new OwnerDto(
                owner.getId(),
                owner.getFullName(),
                owner.getPhone(),
                owner.getEmail(),
                owner.getAddress()
        );
    }

    public List<OwnerDto> toDtoList(@NotNull List<Owner> owners) {
        return owners.stream()
                .map(this::toDto)
                .toList();
    }

    public Owner fromCreateDto(@NotNull CreateOwnerDto dto) {
        Owner owner = new Owner();
        owner.setFullName(dto.fullName());
        owner.setEmail(dto.email());
        return owner;
    }

    public Owner fromDto(Long id, @NotNull OwnerDto dto) {
        Owner owner = new Owner();
        owner.setId(id);
        owner.setFullName(dto.fullName());
        owner.setEmail(dto.email());
        return owner;
    }
}
