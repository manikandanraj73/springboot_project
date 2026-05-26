package com.example.EhCachePractice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EhCachePractice.model.Mobile;

@Repository
public interface MobileRepo extends JpaRepository<Mobile,Integer> {

}
