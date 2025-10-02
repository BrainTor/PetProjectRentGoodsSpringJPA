package com.example.demo.Conroller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo.Objects.DTO.ProfileDTO;
import com.example.demo.Service.JwtService;
import com.example.demo.Service.ProfileService;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    @Autowired
    private ProfileService profileService;

    @Autowired 
    private JwtService jwtService;

    private String getUsername(String token){
        return jwtService.getUsernameFromToken(token.substring(7));
    }

    @PutMapping("/updateTextData")
    public ResponseEntity<String> updateProfile(@RequestBody ProfileDTO profileDTO, @RequestHeader("Authorization") String token){
        profileService.updateTextData(profileDTO , getUsername(token));
        return ResponseEntity.ok("Profile updated successfully");
    }

    @PutMapping("/updatePhoto")
    public ResponseEntity<String> newGood(@RequestPart("photo") MultipartFile photo, @RequestHeader("Authorization") String token){
        profileService.updatePhoto(photo , getUsername(token));
        return ResponseEntity.ok("Good added successfully");
    }

}
