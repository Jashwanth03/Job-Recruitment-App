package com.jobportal.backend.service;


//Who can apply? → Only JOB_SEEKER

//Can recruiter apply to job? →  No

//Can user apply twice to same job? →  No

//What happens if job doesn’t exist? → Error

//What is default application status? → APPLIED

import com.jobportal.backend.dto.ApplicationResponseDto;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository, JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }


    public ApplicationResponseDto applyForJob(Long jobId, Long userId) {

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
        if(alreadyApplied){
            throw new BadRequestException("You have already applied for this Job");
        }

        //Create Application
        Application application = new Application();
        application.setJob(job);
        application.setUser(user);
        application.setStatus(ApplicationStatus.APPLIED);
        //appliedAt is Auto-set by @PrePersist


        Application savedApplication = applicationRepository.save(application);
        return mapToDto(savedApplication);
    }

    //Entities contains Sensitive data so a Dto is Created

    //Why this method? ----> Entities should not be accessible to the controllers(clients) so we create a method
    private ApplicationResponseDto mapToDto(Application application){
        return new ApplicationResponseDto(
                application.getId(),
                application.getJob().getId(),
                application.getUser().getId(),
                application.getStatus().name(),
                application.getAppliedAt()
        );
    }

    public Page<ApplicationResponseDto> getApplicationByUser(Long userId , int page , int pageSize){
        //Fetch User -- > validate
        //      fetch application using paginations
        //      map each application ----> Dto
        //return Page<Dto>


        //fetching user with id
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + userId));

        //fetching application using paginations
        Pageable pageable = PageRequest.of(page, pageSize); //describes how to fetch data --> do not fetch data

        //mapping each appliaction to Dto
        return applicationRepository.findByUser(user,pageable)
                .map(this::mapToDto); // converts application entities to DTO ---> means map.(application -> mapToDto(application))
                //method reference
    }
}
