package com.shop.auth;
import org.springframework.beans.factory.annotation.Value;import org.springframework.boot.ApplicationRunner;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class AdminSeed{
 @Bean ApplicationRunner createInitialAdmin(AccountRepository repo,PasswordEncoder encoder,@Value("${ADMIN_EMAIL:admin@haven.local}")String email,@Value("${ADMIN_PASSWORD:haven_admin_change_me}")String password){return args->{if(!repo.existsByEmail(email.toLowerCase()))repo.save(new Account(email.toLowerCase(),encoder.encode(password),"ADMIN","Pure Cart Admin"));};}
}
