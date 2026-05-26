package com.example.FullStackAuthApplication.service;

import com.example.FullStackAuthApplication.dto.SignupRequest;
import com.example.FullStackAuthApplication.dto.loginRequest;
import com.example.FullStackAuthApplication.entity.UserEntity;
import com.example.FullStackAuthApplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;

    public String signup(SignupRequest signupRequest){
        Optional<UserEntity> existingUser = userRepository.findByEmail(signupRequest.getEmail());
        if(existingUser.isPresent()){
            throw new RuntimeException("User already exists");
        }

        UserEntity user = UserEntity.builder()
                .email(signupRequest.getEmail())
                .name(signupRequest.getName())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .build();

        userRepository.save(user);

        return "User successfully signed Up";
    }

    public String login (loginRequest loginRequest){

//        1st way
//      UserEntity userEntity = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new RuntimeException("User doesn't exist with this email"));
//        if(!passwordEncoder.matches(loginRequest.getPassword(),userEntity.getPassword())){
//            throw new RuntimeException("Password doesn't match");
//        }

//        2nd way
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword())
        );

        UserEntity userEntity = (UserEntity) authentication.getPrincipal();

        assert userEntity != null;
        return jwtService.generateAccessToken(userEntity);

    }

}
