package com.jobportal.backend.repository;

import com.jobportal.backend.entity.Application;
import com.jobportal.backend.entity.Job;
import com.jobportal.backend.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application,Long> {

    boolean existsByUserAndJob(User user, Job job);

    //Pagination = controlled flow or Safety Belt
    // It is a safety Mechanism , eg: prevents Server Crashes , Client Freeze
    //Imagine 1 user applied 10000 jobs , You need to Return all at Once

    //Pagination means breaking big data into small pages.
    //what this means --> Find Applications by this User, but follow these paging rules.
    Page<Application> findByUser(User user , Pageable pageable);
}
