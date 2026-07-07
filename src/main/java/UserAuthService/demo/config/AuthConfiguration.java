package UserAuthService.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
// to make this class as configuration class
public class AuthConfiguration {

    @Bean // to register this as a bean
    public BCryptPasswordEncoder passwordEncoderBean()
    {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
    {
        httpSecurity.csrf(csrf->csrf.disable())
        .authorizeHttpRequests(auth->auth.anyRequest().permitAll());
        return httpSecurity.build();
    }

}
