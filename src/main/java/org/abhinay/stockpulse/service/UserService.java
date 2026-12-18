package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.model.AppUser;
import org.abhinay.stockpulse.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder)
    {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    public Optional<AppUser> register(String userName, String rawPassword)
    {
        if(userRepository.findByUsername(userName).isPresent())
        {
            return Optional.empty();
        }
        AppUser user = new AppUser(userName, passwordEncoder.encode(rawPassword));
        return Optional.of(userRepository.save(user));
    }
}
