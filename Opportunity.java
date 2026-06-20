package com.example.Opportunity_Detector.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Entity
@Data
@NoArgsConstructor

public class Opportunity {

    @Id
    @GeneratedValue
    private Long id;
    private String companyName;
    private String role;
    private String applicationLink;
    private String description;
    private String source;
    private LocalDate createdAt;

    @OneToMany
    List<Comments> CommentInfo = new ArrayList<>();

    @ElementCollection
    Map<String,Integer> Status = new HashMap<>();

}
