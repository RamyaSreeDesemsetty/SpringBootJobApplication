package com.cg.springbootjobapplication.controller;

import com.cg.springbootjobapplication.payload.JobDTO;
import com.cg.springbootjobapplication.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/jobs")
    public ResponseEntity<List<JobDTO>> getAllJobs(){
        return new ResponseEntity<>(jobService.getAllJobs(), HttpStatus.OK);
    }

    @PostMapping("/jobs")
    public ResponseEntity<JobDTO> createJob(@RequestBody JobDTO jobDTO){
        return  new ResponseEntity<>(jobService.createJob(jobDTO),HttpStatus.CREATED);
    }

    @GetMapping("/jobs/{id}")
    public ResponseEntity<JobDTO> getJobById(@PathVariable Long id){
        return new ResponseEntity<>(jobService.getJobById(id),HttpStatus.OK);
    }

    @PutMapping("/jobs/update/{id}")
    public ResponseEntity<JobDTO> updateJob(@PathVariable Long id, @RequestBody JobDTO jobDTO){
        return new ResponseEntity<>(jobService.updateJob(id, jobDTO), HttpStatus.OK);
    }
    @DeleteMapping("/jobs/delete/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        jobService.deleteJob(id);
        return new ResponseEntity<>("Job deleted successfully", HttpStatus.OK);
    }
}
