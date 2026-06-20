package com.example.Opportunity_Detector.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Entity
@Data
@NoArgsConstructor

public class Verification {
    @Id
    @GeneratedValue
    private Long id;

    private int SPAM=0;
    private int SUSPICIOUS=0;
    private int AUTHENTIC=0;
}
