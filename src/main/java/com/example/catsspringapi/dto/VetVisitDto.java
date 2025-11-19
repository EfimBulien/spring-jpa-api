package com.example.catsspringapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VetVisitDto(
        Long id,
        Long catId,
        Long vetId,
        LocalDate visitDate,
        String diagnosis,
        String treatment,
        BigDecimal cost
) { }
