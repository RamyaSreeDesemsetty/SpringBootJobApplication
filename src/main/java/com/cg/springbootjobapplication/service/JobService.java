package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.payload.JobDTO;
import org.springframework.http.HttpStatusCode;

import java.util.List;


public interface JobService {
    List<JobDTO> getAllJobs();

    JobDTO createJob(JobDTO jobDTO);

    JobDTO getJobById(Long id);

    JobDTO updateJob(Long id, JobDTO jobDTO);

    String deleteJob(Long id);
}
