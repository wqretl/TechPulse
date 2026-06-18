package com.example.techpulse.controller;


import com.example.techpulse.dto.VacancyRequest;
import com.example.techpulse.dto.VacancyResponse;
import com.example.techpulse.service.VacancyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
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
    public ResponseEntity <VacancyResponse> createVacancy(@Valid @RequestBody VacancyRequest vacancyRequest) {

        VacancyResponse response = vacancyService.createVacancy(vacancyRequest);

        return ResponseEntity
                .created(URI.create("/pulse/vacancies/" + response.id()))
                .body(response);
    }


    @GetMapping ("/{id}")
    public VacancyResponse getVacancyById(@PathVariable Long id) {
        return vacancyService.getVacancyById(id);
    }


    @DeleteMapping ("/{id}")
    public void deleteVacancyById(@PathVariable Long id) {
        vacancyService.deleteVacancyById(id);
    }


    @PutMapping ("/{id}")
    public VacancyResponse updateVacancyById(@PathVariable Long id,@Valid @RequestBody VacancyRequest vacancyRequest) {

        return vacancyService.updateVacancy(id, vacancyRequest);

    }



}
