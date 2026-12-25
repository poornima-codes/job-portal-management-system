package com.poornima.jobportal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="jobs")
public class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false) private String company;
 @Column(nullable=false) private String location;
 @Column(length=4000) private String description;
 @Column(nullable=false) private String employmentType;
 @ManyToOne(optional=false) private User recruiter;
 private LocalDateTime createdAt=LocalDateTime.now();
 protected Job(){}
 public Job(String title,String company,String location,String description,String employmentType,User recruiter){this.title=title;this.company=company;this.location=location;this.description=description;this.employmentType=employmentType;this.recruiter=recruiter;}
 public Long getId(){return id;} public String getTitle(){return title;} public String getCompany(){return company;}
 public String getLocation(){return location;} public String getDescription(){return description;}
 public String getEmploymentType(){return employmentType;} public String getRecruiterName(){return recruiter.getName();}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
