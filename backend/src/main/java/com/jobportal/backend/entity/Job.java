package com.jobportal.backend.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor

public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 500)
    private String description;

    @Column(nullable = false, length = 100)
    private String location;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    //CASCADE
    /* If a User is saved:
            Should jobs be saved automatically?
       If a User is deleted:
            Should jobs be deleted?
       That behavior is controlled by cascade*/

    @ManyToOne(fetch = FetchType.LAZY) // LAZY data is fetched only when needed
    //@ManyToOne defines a relationship where many child entities reference one parent entity.
    //Cascade controls lifecycle operations like save/delete, and Fetch controls when related data is loaded.
    //In real projects, we usually use LAZY fetch and avoid cascading from child to parent.
    @JoinColumn(name = "user_id",nullable = false)
    private User createdBy;
}
