package com.example.techpulse.repository;

import com.example.techpulse.dto.VacancyRequest;
import com.example.techpulse.dto.VacancyResponse;
import com.example.techpulse.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VacancyRepository extends JpaRepository<Vacancy, Long> {


}
