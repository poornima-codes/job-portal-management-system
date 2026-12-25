package com.poornima.jobportal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="applications",uniqueConstraints=@UniqueConstraint(columnNames={"candidate_id","job_id"}))
public class Application {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User candidate;
 @ManyToOne(optional=false) private Job job;
 @Column(nullable=false) private String status="SUBMITTED";
 private LocalDateTime appliedAt=LocalDateTime.now();
 protected Application(){}
 public Application(User candidate,Job job){this.candidate=candidate;this.job=job;}
 public Long getId(){return id;} public String getStatus(){return status;} public LocalDateTime getAppliedAt(){return appliedAt;}
 public String getCandidateName(){return candidate.getName();} public String getJobTitle(){return job.getTitle();}
}
