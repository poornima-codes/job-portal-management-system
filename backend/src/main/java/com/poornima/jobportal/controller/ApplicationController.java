package com.poornima.jobportal.controller;
import com.poornima.jobportal.repo.*; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/applications")
public class ApplicationController {
 private final UserRepository users; private final ApplicationRepository apps;
 public ApplicationController(UserRepository u,ApplicationRepository a){users=u;apps=a;}
 @GetMapping("/mine") public Object mine(Authentication auth){var u=users.findByEmail(auth.getName()).orElseThrow();return apps.findByCandidateId(u.getId());}
}
