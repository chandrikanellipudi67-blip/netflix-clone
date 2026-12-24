package com.example.demo.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration ;
public interface registration_service {
	public String registration(registration r);
	public String registrations(List<registration> re);
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebyusername(String username);
	public String deletemobilenumber(Long mobilenumber);
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id);
	public registration registrationdatabyusername(String username);
	public registration registrationdatabymobilenumber(Long mobilenumber);
	public registration registrationdatabyemail(String email);
	Optional<com.example.demo.models.registration> registrationdataByid(Integer id);
	String registrations1(List<com.example.demo.models.registration> re);
	public ArrayList<com.example.demo.models.registration> getalldetails();

}

