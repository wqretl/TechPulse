package com.example.techpulse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table ( name = "vacancies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vacancy {
    @Id @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private Long vacancyId;

    @Column ( nullable = false)
    private String vacancyName;

    @Enumerated ( EnumType.STRING)
    private Employment vacancyType;

    @Column ()
    private Long vacancySalary;

    @Column ( nullable = false)
    private String vacancyStack;

    @Column ( name= "created_at")
    private LocalDateTime createAt = LocalDateTime.now();



}
