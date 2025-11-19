package com.example.catsspringapi.repository;

import com.example.catsspringapi.domain.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
}
