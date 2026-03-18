package org.hartford.springsecuritydemo.service;

import org.hartford.springsecuritydemo.dao.UserDaoImpl;
import org.hartford.springsecuritydemo.dao.UserRepository;
import org.hartford.springsecuritydemo.model.myUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService implements UserDetailsService {
    private final UserRepository uRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository uRepo, PasswordEncoder passwordEncoder) {
        this.uRepo = uRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public myUser addUser(myUser u){
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        return uRepo.save(u);
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        myUser mu = uRepo.findByName(username);
        if(mu == null)
            throw new UsernameNotFoundException("User not found");
        return User.withUsername(mu.getName())
                .password(mu.getPassword())
                .roles(mu.getRoles())
                .build();
    }
}
