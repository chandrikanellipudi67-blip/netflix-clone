package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Optional;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registration_service;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class registration_controller {
private final registration_service service ;

     public registration_controller(registration_service service) {
	this.service = service;
}
	@PostMapping("/registration")
    public String registration(@RequestBody registration r) {
    	return service.registration(r);
    }
    @PostMapping("/registrations")
	public String registrations(@RequestBody ArrayList<registration> re) {
		return service.registrations(re);
	}
    @DeleteMapping("/deleteregisterbyid/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
    @DeleteMapping("/deleteregisterbyemail/{email}")
	public String deletebyemail(@PathVariable String email) {
		return service.deletebyemail(email);
	}
    @DeleteMapping("/deleteregisterbyemail/{username}")
	public String deletebyusername(@PathVariable String username) {
		return service.deletebyusername(username);
	}
    @DeleteMapping("/deleteregisterbymobilenumber/{mobilenumber}")
	public String deletemobilenumber(@PathVariable Long mobilenumber) {
		return service.deletemobilenumber(mobilenumber);
	}
    @GetMapping("/registerid/{id}")
	public Optional<com.example.demo.models.registration> registrationdatabyid(@PathVariable Integer id){
		return service.registrationdatabyid(id);
	}
	@GetMapping("/registerusername/{username}")
	public registration registrationdatabyusername(@PathVariable String username) {
		return service.registrationdatabyusername(username);
	}
	@GetMapping("/registermobilenumber/{mobilnumber}")
	public registration registrationdatabymobilenumber(@PathVariable Long mobilenumber) {
		return service.registrationdatabymobilenumber(mobilenumber);
	}
	@GetMapping("/registeremail/{email}")
	public registration registrationdatabyemail(@PathVariable String email) {
		return service.registrationdatabyemail(email);
	}
	
	String registrations1(@ RequestBody ArrayList<com.example.demo.models.registration> re) {
		return service.registrations(re);
	}
	@GetMapping("/registrationsdata")
	public List<registration>getalldetails(){
		return service.getalldetails();
	}

	

}