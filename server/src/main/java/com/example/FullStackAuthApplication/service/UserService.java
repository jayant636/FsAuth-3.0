package com.example.FullStackAuthApplication.service;

import com.example.FullStackAuthApplication.entity.UserEntity;
import com.example.FullStackAuthApplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(()-> new RuntimeException("User doesn't exists"));
    }

    public Optional<UserEntity> getUserbyId(Long userId){
       return  userRepository.findById(userId);
    }
}
