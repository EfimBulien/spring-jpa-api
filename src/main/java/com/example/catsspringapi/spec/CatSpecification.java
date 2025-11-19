package com.example.catsspringapi.spec;

import com.example.catsspringapi.domain.Cat;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;

public final class CatSpecification {
    public static @NotNull Comparator<Cat> getCatComparator(@NotNull String sortField, String sortOrder) {
        Comparator<Cat> comparator = switch (sortField) {
            case "name" -> Comparator.comparing(Cat::getName, String.CASE_INSENSITIVE_ORDER);
            case "age"  -> Comparator.comparing(Cat::getAge);
            case "breed" -> Comparator.comparing(Cat::getBreed, String.CASE_INSENSITIVE_ORDER);
            default     -> Comparator.comparing(Cat::getId);
        };

        if ("desc".equalsIgnoreCase(sortOrder)) {
            comparator = comparator.reversed();
        }
        return comparator;
    }
}