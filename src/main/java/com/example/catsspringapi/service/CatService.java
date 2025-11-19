package com.example.catsspringapi.service;

import com.example.catsspringapi.dto.UpdateCatDto;
import com.example.catsspringapi.domain.Cat;
import com.example.catsspringapi.exception.CatNotFoundException;
import com.example.catsspringapi.exception.DuplicateCatException;
import com.example.catsspringapi.repository.CatRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CatService {
    private final CatRepository catRepository;

    public Cat create(@NotNull Cat cat){
        if (catRepository.existsByName(cat.getName())) {
            throw new DuplicateCatException(cat.getName());
        }
        return catRepository.save(cat);
    }

    public List<Cat> findAll() {
        return catRepository.findAll();
    }

    public Optional<Cat> findById(Long id) {
        return Optional.ofNullable(findCatById(id));
    }

    public Cat update(Long id, @NotNull Cat cat) {
        Cat updatedCat = catRepository.findById(id).orElseThrow(
                () -> new CatNotFoundException(id)
        );

        if (!updatedCat.getName().equals(cat.getName()) &&
                catRepository.existsByName(cat.getName())) {
            throw new DuplicateCatException(cat.getName());
        }

        updatedCat.setName(cat.getName());
        updatedCat.setAge(cat.getAge());
        updatedCat.setBreed(cat.getBreed());

        return catRepository.save(updatedCat);
    }

    public Cat patch(Long id, @NotNull UpdateCatDto updateCat) {
        Cat cat = findCatById(id);

        if (updateCat.hasName()) cat.setName(updateCat.name());
        if (updateCat.hasAge())  cat.setAge(updateCat.age());
        if (updateCat.hasBreed()) cat.setBreed(updateCat.breed());

        return catRepository.save(cat);
    }

    public void delete(Long id) {
        if (!catRepository.existsById(id)) {
            throw new CatNotFoundException(id);
        }
        catRepository.deleteById(id);
    }

    public void deleteAllById(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        catRepository.deleteAllById(ids);
    }

    public Cat findCatById(Long id){
        return catRepository.findById(id).orElseThrow(
                () -> new CatNotFoundException(id)
        );
    }
}
