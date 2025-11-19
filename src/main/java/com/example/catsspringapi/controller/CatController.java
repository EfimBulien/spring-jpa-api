package com.example.catsspringapi.controller;

import com.example.catsspringapi.dto.UpdateCatDto;
import com.example.catsspringapi.domain.Cat;
import static com.example.catsspringapi.spec.CatSpecification.getCatComparator;
import com.example.catsspringapi.exception.CatNotFoundException;
import com.example.catsspringapi.service.CatService;
import com.example.catsspringapi.dto.CatDto;
import com.example.catsspringapi.dto.CreateCatDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cats")
@Tag(name = "Кошки", description = "Операции с кошками")
public class CatController {
    private final CatService catService;

    @Operation(summary = "Получить всех кошек")
    @GetMapping
    public List<CatDto> getAllCats() {
        return catService.findAll().stream()
                .map(cat -> new CatDto(
                        cat.getId(),
                        cat.getName(),
                        cat.getAge(),
                        cat.getBreed()
                ))
                .toList();
    }

    @Operation(summary = "Получить кошку по ID")
    @GetMapping("/{id}")
    public ResponseEntity<CatDto> getCatById(@PathVariable Long id) {
        return catService.findById(id)
                .map(cat -> ResponseEntity.ok(new CatDto(
                        cat.getId(),
                        cat.getName(),
                        cat.getAge(),
                        cat.getBreed()
                )))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Создать кошку",
            description = "Создаёт новую кошку. Возвращает полную информацию с присвоенным ID."
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CatDto createCat(@Valid @RequestBody CreateCatDto createDto) {
        Cat cat = new Cat();

        cat.setName(createDto.name());
        cat.setAge(createDto.age());
        cat.setBreed(createDto.breed());

        Cat saved = catService.create(cat);

        return new CatDto(
                saved.getId(),
                saved.getName(),
                saved.getAge(),
                saved.getBreed()
        );
    }

    @Operation(summary = "Обновить кошку")
    @PutMapping("/{id}")
    public ResponseEntity<CatDto> updateCat(@PathVariable Long id, @Valid @RequestBody CatDto dto) {
        try {
            Cat cat = new Cat();
            cat.setId(id);
            cat.setName(dto.name());
            cat.setAge(dto.age());
            cat.setBreed(dto.breed());

            Cat updated = catService.update(id, cat);

            return ResponseEntity.ok(new CatDto(
                    updated.getId(),
                    updated.getName(),
                    updated.getAge(),
                    updated.getBreed()
            ));
        } catch (CatNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Удалить кошку")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCat(@PathVariable Long id) {
        catService.delete(id);
    }

    @Operation(summary = "Частично обновить кошку (PATCH)")
    @PatchMapping("/{id}")
    public ResponseEntity<CatDto> patchCat(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCatDto dto
    ) {
        try {
            Cat updated = catService.patch(id, dto);
            return ResponseEntity.ok(new CatDto(
                    updated.getId(),
                    updated.getName(),
                    updated.getAge(),
                    updated.getBreed()
            ));
        } catch (CatNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Массово удалить кошек по списку ID")
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCatsByIds(@RequestBody List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            catService.deleteAllById(ids);
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Получить всех кошек с фильтрацией и сортировкой")
    public List<CatDto> getAllCats(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) String breed,
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "asc") String sortOrder
    ) {
        List<Cat> filtered = catService.findAll().stream()
                .filter(cat -> name == null || name.isBlank() || cat.getName()
                        .toLowerCase().contains(name.toLowerCase()))
                .filter(cat -> minAge == null || cat.getAge() >= minAge)
                .filter(cat -> maxAge == null || cat.getAge() <= maxAge)
                .filter(cat -> breed == null || breed.isBlank() || breed.equals(cat.getBreed()))
                .toList();

        return filtered.stream()
                .sorted(getCatComparator(sortField, sortOrder))
                .map(cat -> new CatDto(
                        cat.getId(),
                        cat.getName(),
                        cat.getAge(),
                        cat.getBreed()
                ))
                .toList();
    }
}
