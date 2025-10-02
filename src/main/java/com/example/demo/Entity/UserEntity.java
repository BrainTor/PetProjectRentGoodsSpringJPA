package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    @Column(name = "username", nullable = false, unique = true)
    public String username; 
    public String password;
    public String fullName; 
    public String adress; 
    public String role = "USER";  
    public String phone; 
    public String email; 
    public String photoPath; 


    public UserEntity(String username, String password, String fullName, String adress, String role, String phone, String email) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.adress = adress;
        this.role = role;
        this.phone = phone;
        this.email = email;
    }

    public UserEntity(String username, String password){
        this.username = username;
        this.password = password;
    }

    public UserEntity(){}

    
}
