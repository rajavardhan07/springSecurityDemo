package org.hartford.springsecuritydemo;

import org.hartford.springsecuritydemo.dao.UserDaoImpl;
import org.hartford.springsecuritydemo.dao.UserRepository;
import org.hartford.springsecuritydemo.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication

public class SpringSecurityDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityDemoApplication.class, args);
    }

    @Bean
    public UserDetailsService getUDS(UserRepository uDao,PasswordEncoder pe){
//        UserDetails user = User.withUsername("user")
//                .password(pE.encode("123456"))
//                .roles("USER")
//                .build();
//        UserDetails admin = User.withUsername("admin")
//                .password(pE.encode("123456"))
//                .roles("ADMIN")
//                .build();
//        return new InMemoryUserDetailsManager(user,admin);
        return new UserService(uDao,pe);
    }
    @Bean
    public PasswordEncoder getPE(){
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain mySecurityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(
                        (auth)->auth
                                .requestMatchers("/public/**").permitAll()
                                .requestMatchers("/user/**").hasRole("ADMIN")
                                .requestMatchers("/admin/**").hasRole("USER")
                                .anyRequest().authenticated())
                .formLogin(Customizer.withDefaults())
                    ;
        return http.build();
    }
}
