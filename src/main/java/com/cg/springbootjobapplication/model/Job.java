package com.cg.springbootjobapplication.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    private String jobTitle;
    private String jobDescription;
    private double jobMinSalary;
    private double jobMaxSalary;
    private String jobLocation;

    @ManyToOne
    private Company company;

}
