package com.jobportal.backend.service;


//Who can apply? → Only JOB_SEEKER

//Can recruiter apply to job? →  No

//Can user apply twice to same job? →  No

//What happens if job doesn’t exist? → Error

//What is default application status? → APPLIED

import com.jobportal.backend.entity.Application;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.entity.enums.ApplicationStatus;
import com.jobportal.backend.entity.enums.Role;
import com.jobportal.backend.exceptions.BadRequestException;
import com.jobportal.backend.exceptions.ResourceNotFoundException;
import com.jobportal.backend.repository.ApplicationRepository;
import com.jobportal.backend.repository.JobRepository;
import com.jobportal.backend.repository.UserRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    /*
     * fetch user and job ---> NO = ResourceNotFoundException
     * check role == JOB_SEEKER ---> No = BadResourceException
     *       if yes --> already applied? --> SAME
     *       else ---> Apply and change status
     * Save application and return it
     *
     * */

    ApplicationRepository applicationRepository;
    UserRepository userRepository;
    JobRepository jobRepository;

    public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository, JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }


    public Application applyForJob(Long jobId, Long userId) {

        //Fetching user & job
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + userId));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(()-> new ResourceNotFoundException("Job not found with id : " + jobId));


        //validate role
        if(user.getRole() != Role.JOB_SEEKER){
            throw new BadRequestException("You are not allowed to Apply for this job");
        }

        //check duplicate application
        boolean alreadyApplied = applicationRepository.existsByUserAndJob(user,job);
        if(!alreadyApplied){
            throw new BadRequestException("You have already applied for this Job");
        }

        //Create Application
        Application application = new Application();
        application.setJob(job);
        application.setUser(user);
        application.setStatus(ApplicationStatus.APPLIED);
        //appliedAt is Auto-set by @PrePersist

        return applicationRepository.save(application);
    }
}
