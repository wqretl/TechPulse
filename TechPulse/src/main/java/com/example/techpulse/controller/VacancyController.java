package com.example.techpulse.controller;


import com.example.techpulse.dto.VacancyRequest;
import com.example.techpulse.dto.VacancyResponse;
import com.example.techpulse.service.VacancyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pulse/vacancies")
@RequiredArgsConstructor
public class VacancyController {

    private final VacancyService vacancyService;

    @GetMapping
    public List<VacancyResponse> getAllVacancies() {

        return vacancyService.getAllVacancies();

    }


    @PostMapping
    public VacancyResponse createVacancy(@Valid @RequestBody VacancyRequest vacancyRequest) {

        return vacancyService.createVacancy(vacancyRequest);




    }



}
