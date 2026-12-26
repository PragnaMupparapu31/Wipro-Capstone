package com.shop.auth;
import java.nio.charset.StandardCharsets;
import java.util.*;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController @RequestMapping("/api/auth") public class AuthController {
 private final AccountRepository accounts; private final PasswordEncoder encoder;
 private final SecretKey key;
 public AuthController(AccountRepository accounts,PasswordEncoder encoder,@org.springframework.beans.factory.annotation.Value("${app.jwt.secret}") String secret){this.accounts=accounts;this.encoder=encoder;this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
 public record Credentials(@NotBlank @Email String email,@NotBlank @Size(min=8,max=100) String password,String name){}
 @PostMapping("/register") public ResponseEntity<Map<String,Object>> register(@Valid @RequestBody Credentials request){if(accounts.existsByEmail(request.email().toLowerCase()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered"); Account a=accounts.save(new Account(request.email().toLowerCase(),encoder.encode(request.password()),"CUSTOMER",request.name()));return ResponseEntity.status(201).body(token(a));}
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody Credentials request){Account a=accounts.findByEmail(request.email().toLowerCase()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));if(!encoder.matches(request.password(),a.passwordHash))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password");return token(a);}
 @GetMapping("/me") @PreAuthorize("isAuthenticated()") public Map<String,Object> me(org.springframework.security.core.Authentication auth){String email=auth.getName();Account a=accounts.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));return Map.of("id",a.id,"email",a.email,"name",a.displayName==null?"":a.displayName,"role",a.role);}
 private Map<String,Object> token(Account a){String jwt=Jwts.builder().subject(a.email).claim("role",a.role).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+86400000L)).signWith(key).compact();return Map.of("token",jwt,"tokenType","Bearer","expiresIn",86400,"id",a.id,"email",a.email,"name",a.displayName==null?"":a.displayName,"role",a.role);}
}
