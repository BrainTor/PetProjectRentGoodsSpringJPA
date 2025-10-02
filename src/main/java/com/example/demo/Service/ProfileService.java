package com.example.demo.Service;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.UserEntity;
import com.example.demo.Objects.DTO.ProfileDTO;
import com.example.demo.Repos.UserRepo;

@Service
public class ProfileService {
    @Autowired
    private UserRepo userRepo;


    String dirToUserPhotos = "Users/Photo/";

    ProfileService(){
        File dir = new File(dirToUserPhotos);
        if(!dir.exists()){
            dir.mkdirs();
        }
    }

    public void updateTextData(ProfileDTO profileDTO, String username){

        UserEntity user = userRepo.findByUsername(username);
        user.fullName = profileDTO.fullName;
        user.adress = profileDTO.adress;
        user.phone = profileDTO.phone;
        user.email = profileDTO.email;
        userRepo.save(user);
    }
    
    public void savePhoto(UserEntity user, MultipartFile photo){
        user.photoPath = dirToUserPhotos +  user.username + "_" + photo.getOriginalFilename() +  photo.getContentType();
        try{
            byte[] bytes = photo.getBytes();
            Path path = Paths.get(dirToUserPhotos + user.photoPath);
            Files.write(path, bytes);
            userRepo.save(user);
        }
        catch(IOException e){
            System.err.println("Error writing photo to file: " + e.getMessage());
        }
    }

    public void updatePhoto(MultipartFile photo, String username){
        UserEntity user = userRepo.findByUsername(username);

        if(user.photoPath != null){
            String photoPath = user.photoPath;
            File file = new File(photoPath);
            if(file.exists()){
                file.delete();
            }
            savePhoto(user, photo);
        }
        else savePhoto(user, photo);
        

    }
    
}
