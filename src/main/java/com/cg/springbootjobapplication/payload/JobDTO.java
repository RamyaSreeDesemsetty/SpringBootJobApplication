package com.cg.springbootjobapplication.payload;

import com.cg.springbootjobapplication.model.Company;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobDTO {
    private Long jobId;

    private String jobTitle;
    private String jobDescription;
    private double jobMinSalary;
    private double jobMaxSalary;
    private String jobLocation;

    private Company company;


}
