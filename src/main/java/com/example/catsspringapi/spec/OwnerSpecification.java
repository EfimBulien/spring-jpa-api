package com.example.catsspringapi.spec;

import com.example.catsspringapi.domain.Owner;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;

public final class OwnerSpecification {
    public static @NotNull Comparator<Owner> getOwnerComparator(@NotNull String sortField, String sortOrder) {
        Comparator<Owner> comparator = switch (sortField) {
            case "fullName" -> Comparator.comparing(Owner::getFullName, String.CASE_INSENSITIVE_ORDER);
            case "phone"    -> Comparator.comparing(Owner::getPhone);
            case "email"    -> Comparator.comparing(Owner::getEmail, String.CASE_INSENSITIVE_ORDER);
            case "address"  -> Comparator.comparing(
                    owner -> owner.getAddress() != null ? owner.getAddress() : "",
                    String.CASE_INSENSITIVE_ORDER
            );
            default         -> Comparator.comparing(Owner::getId);
        };

        if ("desc".equalsIgnoreCase(sortOrder)) {
            comparator = comparator.reversed();
        }
        return comparator;
    }
}
