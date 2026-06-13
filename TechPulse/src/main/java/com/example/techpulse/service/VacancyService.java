package com.example.techpulse.service;

import com.example.techpulse.dto.VacancyRequest;
import com.example.techpulse.dto.VacancyResponse;
import com.example.techpulse.entity.Vacancy;
import com.example.techpulse.repository.VacancyRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;


@Service
@AllArgsConstructor

public class VacancyService {

    private final VacancyRepository vacancyRepository;

    public VacancyResponse createVacancy(VacancyRequest vacancyRequest) {

        Vacancy vacancy = new Vacancy();
        vacancy.setVacancyName(vacancyRequest.vacancyTitle());
        vacancy.setVacancyStack(vacancyRequest.vacancyDescription());
        Vacancy savedVacancy = vacancyRepository.save(vacancy);



        return new VacancyResponse(
                savedVacancy.getVacancyId(),
                savedVacancy.getVacancyName(),
                savedVacancy.getVacancyStack()

        );

    }

    public List <VacancyResponse> getAllVacancies() {


            List<VacancyResponse> vacancies = new ArrayList<>();

            for (Vacancy vacancy : vacancyRepository.findAll()) {
                VacancyResponse response = new VacancyResponse(
                        vacancy.getVacancyId(),
                        vacancy.getVacancyName(),
                        vacancy.getVacancyStack()
                );
                vacancies.add(response);

            }

            return vacancies;

    }

    public VacancyResponse getVacancyById(Long vacancyId) {

        Vacancy vacancy = vacancyRepository.findById(vacancyId).orElseThrow(()->new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Вакансия не найдена"
        ));

        return new VacancyResponse(
                vacancy.getVacancyId(),
                vacancy.getVacancyName(),
                vacancy.getVacancyStack()
        );


    }


    public void deleteVacancyById(Long vacancyId) {
        Vacancy vacancy = vacancyRepository.findById(vacancyId)
                .orElseThrow(()->

                    new ResponseStatusException(HttpStatus.NO_CONTENT,
                            "Вакансия не найдена"));

    vacancyRepository.delete(vacancy);

    }


    public VacancyResponse updateVacancy (Long id,VacancyRequest vacancyRequest) {

        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Вакансия не найдена")
        );

        vacancy.setVacancyName(vacancyRequest.vacancyTitle());
        vacancy.setVacancyStack(vacancyRequest.vacancyDescription());

        Vacancy savedVacancy = vacancyRepository.save(vacancy);

        return new VacancyResponse(
                savedVacancy.getVacancyId(),
                savedVacancy.getVacancyName(),
                savedVacancy.getVacancyStack()
        );


    }


}
