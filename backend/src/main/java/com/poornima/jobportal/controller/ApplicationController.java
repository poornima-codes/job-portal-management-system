package com.poornima.jobportal.controller;
import com.poornima.jobportal.repo.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.List;
@RestController @RequestMapping("/api/applications")
public class ApplicationController {
 private final UserRepository users; private final ApplicationRepository apps;
 public ApplicationController(UserRepository u,ApplicationRepository a){users=u;apps=a;}
 public record ApplicationView(Long id,String jobTitle,String status,LocalDateTime appliedAt){}
 @GetMapping("/mine") public List<ApplicationView> mine(Authentication auth){
  var u=users.findByEmail(auth.getName()).orElseThrow();
  return apps.findByCandidateId(u.getId()).stream().map(a->new ApplicationView(a.getId(),a.getJobTitle(),a.getStatus(),a.getAppliedAt())).toList();
 }
}
