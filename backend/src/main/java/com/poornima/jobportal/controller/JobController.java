package com.poornima.jobportal.controller;
import com.poornima.jobportal.model.*; import com.poornima.jobportal.repo.*; import org.springframework.http.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/jobs")
public class JobController {
 private final JobRepository jobs; private final UserRepository users; private final ApplicationRepository apps;
 public JobController(JobRepository j,UserRepository u,ApplicationRepository a){jobs=j;users=u;apps=a;}
 public record JobRequest(String title,String company,String location,String description,String employmentType){}
 @GetMapping public List<Job> list(@RequestParam(defaultValue="") String q){return jobs.search(q);}
 @PostMapping public ResponseEntity<?> create(@RequestBody JobRequest r,Authentication auth){
  if(auth==null)return ResponseEntity.status(401).body(Map.of("error","Login required"));
  User u=users.findByEmail(auth.getName()).orElseThrow();if(u.getRole()!=User.Role.RECRUITER)return ResponseEntity.status(403).body(Map.of("error","Recruiter account required"));
  return ResponseEntity.status(201).body(jobs.save(new Job(r.title(),r.company(),r.location(),r.description(),r.employmentType(),u)));
 }
 @PostMapping("/{id}/apply") public ResponseEntity<?> apply(@PathVariable Long id,Authentication auth){
  if(auth==null)return ResponseEntity.status(401).body(Map.of("error","Login required"));
  User u=users.findByEmail(auth.getName()).orElseThrow();if(u.getRole()!=User.Role.CANDIDATE)return ResponseEntity.status(403).body(Map.of("error","Candidate account required"));
  Job j=jobs.findById(id).orElse(null);if(j==null)return ResponseEntity.notFound().build();
  if(apps.existsByCandidateIdAndJobId(u.getId(),id))return ResponseEntity.status(409).body(Map.of("error","Already applied"));
  return ResponseEntity.status(201).body(apps.save(new Application(u,j)));
 }
}
