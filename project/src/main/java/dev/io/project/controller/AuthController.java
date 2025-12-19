package dev.io.project.controller;

import dev.io.project.models.User;
import dev.io.project.repository.UserRepository;
import dev.io.project.service.UserService;
import dev.io.project.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final UserService userServ;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jUtil;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> body){
        String email=body.get("email");
        String password=passwordEncoder.encode(body.get("password"));

        if(userRepo.findByEmail(email).isPresent())
            return new ResponseEntity<>("Email already exists!",HttpStatus.CONFLICT);

        userServ.createUser(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("Successfully Registered!",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> body){
        String email=body.get("email");
        String password=body.get("password");

        var userOptional = userRepo.findByEmail(email);
        if(userOptional.isEmpty())
            return new ResponseEntity<>("No such user exists!",HttpStatus.UNAUTHORIZED);

        User user = userOptional.get();
        if(!passwordEncoder.matches(password, user.getPassword())){
            return new ResponseEntity<>("Invalid User!", HttpStatus.UNAUTHORIZED);
        }
        String token = jUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));

    }
}
