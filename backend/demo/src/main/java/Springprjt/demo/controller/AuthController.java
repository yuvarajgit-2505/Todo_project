package Springprjt.demo.controller;

import Springprjt.demo.models.User;
import Springprjt.demo.repository.UserRepository;
import Springprjt.demo.service.UserService;
import Springprjt.demo.utils.Jwtutil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final Jwtutil jwtutil;

    @PostMapping("/register")
    public ResponseEntity<String> registeruser(@RequestBody Map<String,String>body){
        String email=body.get("email");
        String password=  passwordEncoder.encode(body.get("password"));

        if(userRepository.findByEmail(email).isPresent()){
           return new ResponseEntity<>("Email already existed",HttpStatus.CONFLICT);
        }
        userService.createUser(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("Successfully registerd",HttpStatus.CREATED);

    }
    @PostMapping("/login")
    public ResponseEntity<?> loginuser(@RequestBody Map<String,String>body){
        String email= body.get("email");
        String password= body.get("password");
        var userOptional=userRepository.findByEmail(email);
        if(userOptional.isEmpty()){
            return new ResponseEntity<>("User not registerd",HttpStatus.UNAUTHORIZED);
        }
        User user=userOptional.get();
        if (!passwordEncoder.matches(password,user.getPassword())){
            return new ResponseEntity<>("Invalid user",HttpStatus.UNAUTHORIZED);
        }
        String Token=jwtutil.generateToken(email);
        return ResponseEntity.ok(Map.of("Token",Token));

    }
    @GetMapping("/me")
    public ResponseEntity<?> getLoggedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(user);
    }

}
