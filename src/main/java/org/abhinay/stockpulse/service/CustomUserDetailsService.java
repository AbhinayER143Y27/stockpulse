package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.model.AppUser;
import org.abhinay.stockpulse.model.UserPrincipal;
import org.abhinay.stockpulse.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        AppUser user = userRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User not found"));
        //.orElseThrow will open the box and will check whether the app user is there or not or else it will throw the error.
        return new UserPrincipal(user);
    }
}
