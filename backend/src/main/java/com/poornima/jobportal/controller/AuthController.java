package com.poornima.jobportal.controller;
import com.poornima.jobportal.model.User; import com.poornima.jobportal.repo.UserRepository; import com.poornima.jobportal.security.JwtService; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public record Register(@NotBlank String name,@Email String email,@Size(min=8) String password,User.Role role){}
 public record Login(@Email String email,@NotBlank String password){}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody @jakarta.validation.Valid Register r){
  if(users.findByEmail(r.email()).isPresent())return ResponseEntity.status(409).body(Map.of("error","Email already registered"));
  User.Role role=r.role()==null?User.Role.CANDIDATE:r.role();if(role==User.Role.ADMIN)return ResponseEntity.badRequest().body(Map.of("error","Invalid role"));
  User u=users.save(new User(r.name(),r.email(),encoder.encode(r.password()),role));return ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),u.getRole().name()),"name",u.getName(),"role",u.getRole()));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Login r){var u=users.findByEmail(r.email()).orElse(null);if(u==null||!encoder.matches(r.password(),u.getPassword()))return ResponseEntity.status(401).body(Map.of("error","Invalid email or password"));return ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),u.getRole().name()),"name",u.getName(),"role",u.getRole()));}
}
