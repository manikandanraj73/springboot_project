package com.example.mobile_inventory_system.service;

import java.lang.System.Logger;
import java.util.List;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.cache.interceptor.SimpleKey;
import org.springframework.stereotype.Service;

import com.example.mobile_inventory_system.model.Mobile;
import com.example.mobile_inventory_system.repository.MobileRepo;

import lombok.ToString;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class MobileService {
@Autowired
private MobileRepo mobileRepo;
@Autowired
private CacheManager cacheManager;



@Cacheable(value="mobiles")
public List<Mobile> mobileList() {
	
//	add log.warn for check the logger file for debugging practice
	log.warn("call the list of Mobile method");
	
//this for checking the caches works or not in simple way
	System.out.println("from db...");
	
return mobileRepo.findAll();	
}
@CacheEvict(value = "mobiles",allEntries = true)
public String addMobile(Mobile mobile) {
	log.warn("call the add method");
	if(!mobileRepo.existsById(mobile.getId())) {
		log.info("mobile added");
	mobileRepo.save(mobile);
	return "Added";}
	return "not added";
}
@Cacheable(value = "mobiles",key = "#id")
public Mobile getMobileById(int id) {
//	check for logger
	log.info("get by id called");
	
//	print the cache using cacheManager
	System.out.println(cacheManager.getCache("mobile").get(id));
	
	//this for checking the caches works or not in simple way
	System.out.println("DB hitt");
		return mobileRepo.findById(id).orElse(new Mobile());
}

@CachePut(value = "mobile",key="#mobile.id")
@CacheEvict(value = "mobiles",allEntries = true)
public Mobile updateMobile(Mobile mobile) {
	log.info("mobiles update called");
	return mobileRepo.save(mobile);
}

@Caching(evict = {
@CacheEvict(value = "mobile",key  = "#id"),
@CacheEvict(value = "mobiles",allEntries = true)})
public String deleteMobile(int id) {
	
//	logger needs
	log.info("delete method called");
	if(mobileRepo.existsById(id)) {
		
//		logger check
		log.info("deleted success");
		mobileRepo.deleteById(id);
		return"Successfully deleted";
	}
	return"not found";
}

}
