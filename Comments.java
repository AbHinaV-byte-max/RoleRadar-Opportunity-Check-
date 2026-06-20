package com.example.Opportunity_Detector.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class Comments {

    @Id
    @GeneratedValue
    private Long id;
    private String content;
    private LocalDateTime createdAt;
}
