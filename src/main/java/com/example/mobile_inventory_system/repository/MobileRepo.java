package com.example.mobile_inventory_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mobile_inventory_system.model.Mobile;

@Repository
public interface MobileRepo extends JpaRepository<Mobile,Integer> {

}
