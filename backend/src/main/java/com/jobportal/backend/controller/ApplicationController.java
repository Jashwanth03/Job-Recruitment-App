package com.jobportal.backend.controller;


import com.jobportal.backend.dto.ApplicationResponseDto;
import com.jobportal.backend.service.ApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/apply")
    public ApplicationResponseDto applyForJob(@RequestParam Long userId, @RequestParam Long jobId){
        return applicationService.applyForJob(jobId,userId);
    }


    @GetMapping("/user/{userId}")
    public Page<ApplicationResponseDto> getUserApplications(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize
    ){
        return applicationService.getApplicationByUser(userId,page,pageSize);
    }
}
