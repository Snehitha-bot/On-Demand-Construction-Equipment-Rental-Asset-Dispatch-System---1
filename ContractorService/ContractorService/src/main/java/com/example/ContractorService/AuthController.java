
package com.example.ContractorService;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private ContractorRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtEncoder jwtEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        if (repo.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Email already registered");
        }

        ContractorEntity contractor = new ContractorEntity();
        contractor.setCompanyName(request.getCompanyName());
        contractor.setEmail(request.getEmail());
        contractor.setPassword(passwordEncoder.encode(request.getPassword()));
        contractor.setCreditRating(request.getCreditRating());

        repo.save(contractor);

        return ResponseEntity.ok(
                new AuthResponse(
                        generateToken(contractor.getEmail()),
                        "Registration successful"
                )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        var result = repo.findByEmail(request.getEmail());

        if (result.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        ContractorEntity contractor = result.get();

        if (!passwordEncoder.matches(
                request.getPassword(), contractor.getPassword())) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        return ResponseEntity.ok(
                new AuthResponse(
                        generateToken(contractor.getEmail()),
                        "Login successful"
                )
        );
    }

    private String generateToken(String email) {

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("contractor-service")
                .issuedAt(now)
                .expiresAt(now.plus(2, ChronoUnit.HOURS))
                .subject(email)
                .build();

        return jwtEncoder.encode(
                JwtEncoderParameters.from(
                        org.springframework.security.oauth2.jwt
                                .JwsHeader.with(MacAlgorithm.HS256).build(),
                        claims
                )
        ).getTokenValue();
    }
}
