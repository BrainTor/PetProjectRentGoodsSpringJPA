package com.example.demo.Repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.GoodsEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Objects.Usefull_Objects.GoodsEnums;

@Repository
public interface GoodsRepo extends JpaRepository<GoodsEntity, Long> {
    public List<GoodsEntity> findByCategory(GoodsEnums.GoodsCategory category);
    public List<GoodsEntity> findByCityName(String cityName);
    public List<GoodsEntity> findByUserAdded(UserEntity userAdded);
    public List<GoodsEntity> findByStreet(String street);
    public List<GoodsEntity> findByAccessType(GoodsEnums.GoodsAccessType accessType);
    public List<GoodsEntity> findByOrderingType(GoodsEnums.GoodsOrderingType orderingType);
} 
