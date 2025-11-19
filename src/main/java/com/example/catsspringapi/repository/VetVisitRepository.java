package com.example.catsspringapi.repository;

import com.example.catsspringapi.domain.VetVisit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VetVisitRepository extends JpaRepository<VetVisit, Long> {
}
