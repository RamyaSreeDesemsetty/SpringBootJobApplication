package com.cg.springbootjobapplication.service;

import com.cg.springbootjobapplication.exception.APIException;
import com.cg.springbootjobapplication.model.Job;
import com.cg.springbootjobapplication.payload.JobDTO;
import com.cg.springbootjobapplication.repository.JobRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService{

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public List<JobDTO> getAllJobs() {
        List<Job> jobs = jobRepository.findAll();

        if(jobs.isEmpty()) throw new APIException("No Jobs Found");

        List<JobDTO> jobDTOS = jobs.stream().map(job->modelMapper.map(job, JobDTO.class)).toList();

        return  jobDTOS;
    }

    @Override
    public JobDTO createJob(JobDTO jobDTO) {

        Job job = modelMapper.map(jobDTO,Job.class);
        Job savedJob = jobRepository.save(job);

        return  modelMapper.map(savedJob, JobDTO.class);
    }

    @Override
    public JobDTO getJobById(Long id) {

        Job job = jobRepository.findById(id).orElseThrow(()-> new APIException("Job with id: "+id+" not found"));

        return modelMapper.map(job,JobDTO.class);
    }

    @Override
    public JobDTO updateJob(Long id, JobDTO jobDTO) {

        Job job = modelMapper.map(jobDTO,Job.class);
        Job existingJob = jobRepository.findById(id).orElseThrow(() -> new APIException("Job with id: " + id + " not found"));

        if (existingJob != null) {
            existingJob.setJobTitle(job.getJobTitle());
            existingJob.setJobDescription(job.getJobDescription());
            existingJob.setJobMinSalary(job.getJobMinSalary());
            existingJob.setJobMaxSalary(job.getJobMaxSalary());
            existingJob.setJobLocation(job.getJobLocation());
            existingJob.setCompany(job.getCompany());

        }

            Job updatedJob = jobRepository.save(existingJob);
            return modelMapper.map(updatedJob, JobDTO.class);
        }


    @Override
    public String deleteJob(Long id) {
 Job job = jobRepository.findById(id).orElseThrow(() -> new APIException("Job with id: " + id + " not found"));
 if (job != null) {
     jobRepository.deleteById(id);
     return "Job deleted successfully";
 } else {
     return "Job not found";
 }
    }
}
