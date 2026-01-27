package com.jobportal.backend.controller;

import com.jobportal.backend.dto.JobDetailResponseDto;
import com.jobportal.backend.dto.JobResponseDto;
import com.jobportal.backend.service.JobService;
import org.springframework.data.domain.Page;

import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/jobs")
public class JobController {

   private final JobService jobService;
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public Page<JobResponseDto> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return jobService.getAllJobs(page,size);
    }

    @GetMapping("/{jobId}")
    public JobDetailResponseDto getJobById(@PathVariable Long jobId){
        return jobService.getJobById(jobId);
    }


}
