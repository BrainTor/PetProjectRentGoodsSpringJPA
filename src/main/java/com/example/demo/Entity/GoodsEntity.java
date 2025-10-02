package com.example.demo.Entity;

import java.util.Date;

import com.example.demo.Objects.Usefull_Objects.GoodsEnums;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "goods")

public class GoodsEntity {

    public GoodsEntity() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    public String name; 

    public Double price;

    public Date createdAt;

    public Date lastUpdate; 

    @jakarta.persistence.ManyToOne
    @jakarta.persistence.JoinColumn(name = "idUserAdded", referencedColumnName = "id")
    public UserEntity userAdded;

    public GoodsEnums.GoodsCategory category;

    public GoodsEnums.GoodsAccessType accessType;

    public GoodsEnums.GoodsOrderingType orderingType;

    public String description;

    public String [] imagesName;

    public String cityName; 

    public String street; 

    public String homeNumber;

    public String housingComplex;
    
    public String timeOrdering; 

}
