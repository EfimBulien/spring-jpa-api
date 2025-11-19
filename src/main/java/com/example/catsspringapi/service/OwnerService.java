package com.example.catsspringapi.service;

import com.example.catsspringapi.dto.UpdateOwnerDto;
import com.example.catsspringapi.domain.Owner;
import com.example.catsspringapi.repository.OwnerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OwnerService {
    private final OwnerRepository ownerRepository;

    public Owner create(Owner owner){
        return ownerRepository.save(owner);
    }

    public List<Owner> findAll() {
        return ownerRepository.findAll();
    }

    public Optional<Owner> findById(Long id) {
        return Optional.ofNullable(findOwnerById(id));
    }

    public Owner update(Long id, @NotNull Owner ownerDetails) {
        Owner updatedOwner = findOwnerById(id);

        updatedOwner.setFullName(ownerDetails.getFullName());
        updatedOwner.setAddress(ownerDetails.getAddress());
        updatedOwner.setEmail(ownerDetails.getEmail());
        updatedOwner.setPhone(ownerDetails.getPhone());

        return ownerRepository.save(updatedOwner);
    }

    public Owner patch(Long id, @NotNull UpdateOwnerDto updateOwner) {
        Owner owner = findOwnerById(id);

        if (updateOwner.hasFullName()) owner.setFullName(updateOwner.fullName());
        if (updateOwner.hasPhone())    owner.setPhone(updateOwner.phone());
        if (updateOwner.hasEmail())    owner.setEmail(updateOwner.email());
        if (updateOwner.hasAddress())  owner.setAddress(updateOwner.address());

        return ownerRepository.save(owner);
    }

    public void delete(Long id) {
        Owner owner = findOwnerById(id);
        ownerRepository.delete(owner);
    }

    public Owner findOwnerById(Long id){
        return ownerRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Владелец с ID " + id + " не найден")
        );
    }

    public void deleteAllById(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return;
        ownerRepository.deleteAllById(ids);
    }
}
