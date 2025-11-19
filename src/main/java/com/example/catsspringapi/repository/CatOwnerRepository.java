package com.example.catsspringapi.repository;

import com.example.catsspringapi.domain.CatOwner;
import com.example.catsspringapi.domain.CatOwnerId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

interface CatOwnerRepository extends JpaRepository<CatOwner, CatOwnerId> {
    List<CatOwner> findByCatId(Long catId);
    List<CatOwner> findByOwnerId(Long ownerId);
}
