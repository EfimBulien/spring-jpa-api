package com.example.catsspringapi.repository;

import com.example.catsspringapi.domain.Cat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatRepository extends JpaRepository<Cat, Long> {
    boolean existsByName(String name);
}
