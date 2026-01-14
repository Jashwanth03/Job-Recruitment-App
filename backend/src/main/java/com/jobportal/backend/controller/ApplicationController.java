package com.jobportal.backend.controller;


import com.jobportal.backend.entity.Application;
import com.jobportal.backend.repository.ApplicationRepository;
import com.jobportal.backend.service.ApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/apply")
    public Application applyForJob(@RequestParam Long userId, @RequestParam Long jobId){
        return applicationService.applyForJob(jobId,userId);
    }
}
