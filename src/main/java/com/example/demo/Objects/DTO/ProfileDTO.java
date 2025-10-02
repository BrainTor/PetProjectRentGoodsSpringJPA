package com.example.demo.Objects.DTO;

public class ProfileDTO {
    public String fullName; 
    public String adress; 
    public String phone; 
    public String email; 


    public ProfileDTO(String fullName, String adress, String phone, String email) {
        this.fullName = fullName;
        this.adress = adress;
        this.phone = phone;
        this.email = email;
    }
}
