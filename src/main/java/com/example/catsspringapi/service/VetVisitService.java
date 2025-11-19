package com.example.catsspringapi.service;

import com.example.catsspringapi.domain.VetVisit;
import com.example.catsspringapi.repository.VetVisitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VetVisitService {
    private final VetVisitRepository vetVisitRepository;

    public List<VetVisit> findAll() {
        return vetVisitRepository.findAll();
    }

    public Optional<VetVisit> findById(Long id) {
        return vetVisitRepository.findById(id);
    }
}
