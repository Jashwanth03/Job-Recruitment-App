package com.jobportal.backend.service;

import com.jobportal.backend.dto.JobDetailResponseDto;
import com.jobportal.backend.dto.JobResponseDto;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.exceptions.ResourceNotFoundException;
import com.jobportal.backend.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class JobService {


    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {

        this.jobRepository = jobRepository;
    }

    //paging jobs
    public Page<JobResponseDto> getAllJobs(int page , int size){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        return jobRepository.findAll(pageable).map(this::mapToDto);

    }
    private JobResponseDto mapToDto(Job jobs) {
        return new JobResponseDto(
                jobs.getId(),
                jobs.getTitle(),
                jobs.getDescription(),
                jobs.getLocation(),
                jobs.getCreatedBy().getFirstName(),
                jobs.getCreatedAt()
        );
    }

    private JobDetailResponseDto mapToDetailDto(Job jobs) {
        return new JobDetailResponseDto(
                jobs.getId(),
                jobs.getTitle(),
                jobs.getDescription(),
                jobs.getLocation(),
                jobs.getCreatedBy().getFirstName(),
                jobs.getCreatedAt()
        );
    }

    public JobDetailResponseDto getJobById(Long jobId){
        Job job = jobRepository.findById(jobId)
                .orElseThrow(()-> new ResourceNotFoundException("Job not found with Id : "+jobId));

        return mapToDetailDto(job);
    }
}
