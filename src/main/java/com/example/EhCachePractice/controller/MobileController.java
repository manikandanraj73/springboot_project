package com.example.EhCachePractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EhCachePractice.model.Mobile;
import com.example.EhCachePractice.repo.MobileRepo;
import com.example.EhCachePractice.service.MobileService;

@RestController
public class MobileController {
@Autowired
private MobileService mobileService;
  
@GetMapping("/mobiles")
public List<Mobile>mobileList(){
	return mobileService.mobileList();
}
@PostMapping("/mobiles")
public String addMobile(@RequestBody Mobile mobile) {
	return mobileService.addMobile(mobile);
}
@GetMapping("mobiles/{id}")
public Mobile getById(@PathVariable int id) {
	return mobileService.getById(id);
}
@PutMapping("mobiles")
public Mobile updateMobile(@RequestBody Mobile mobile) {
	return mobileService.updateMobile(mobile);
}
@DeleteMapping("mobiles/{id}")
public String deleteMobile(@PathVariable int id) {
	return mobileService.deleteMobile(id);
}
}
