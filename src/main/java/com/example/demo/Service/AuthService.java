package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Objects.DTO.UserDTO;
import com.example.demo.Repos.UserRepo;

@Service
public class AuthService {
    @Autowired
    private  JwtService jwtService;
    @Autowired 
    private UserRepo userRepo; 
    @Autowired
    private BcriptService bcriptService;


    public String register(UserDTO user){
        if(userRepo.findByUsername(user.username) != null){
            return null;
        }
        UserEntity userEntity = new UserEntity(user.username, bcriptService.encodePassword(user.password));
        userRepo.save(userEntity);
        String token = jwtService.generalToken(user.username);
        return token;
    }

    public String login(UserDTO user){
        UserEntity userEntity = userRepo.findByUsername(user.username);
        if(userEntity == null || !bcriptService.matches(user.password, userEntity.password)){
            return null;
        }
        String token = jwtService.generalToken(user.username);
        return token;
    }
}
