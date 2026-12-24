
package com.example.demo.service.serviceimple;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repo;
import com.example.demo.service.registration_service;

@Service
public class registration_serviceimple implements registration_service {

    private final registration_repo repo;

    public registration_serviceimple(registration_repo repo) {
        this.repo = repo;
    }

    @Override
    public String registration(registration r) {
        repo.save(r);
        return "Successfully added";
    }

    @Override
    public String registrations(List<registration> re) {
        repo.saveAll(re);
        return "Successfully inserted";
    }

    @Override
    public String deletebyid(Integer id) {
        repo.deleteById(id);
        return "Successfully deleted: " + id;
    }

    @Override
    public String deletebyemail(String email) {
        repo.findByEmail(email);
        return "Successfully deleted: " + email;
    }

    @Override
    public String deletebyusername(String username) {
        repo.deleteByUsername(username);
        return "Successfully deleted: " + username;
    }

    @Override
    public String deletemobilenumber(Long mobilenumber) {
        repo.deleteByMobilenumber(mobilenumber);
        return "Successfully deleted: " + mobilenumber;
    }

    @Override
    public Optional<registration> registrationdatabyid(Integer id) {
        return repo.findById(id);
    }

    @Override
    public registration registrationdatabyusername(String username) {
        return repo.deleteByUsername(username);
    }

    @Override
    public registration registrationdatabymobilenumber(Long mobilenumber) {
        return repo.deleteByMobilenumber(mobilenumber);
    }

    @Override
    public registration registrationdatabyemail(String email) {
        return repo.findByEmail(email);
    }

    @Override
    public ArrayList<registration> getalldetails() {
        return new ArrayList<>(repo.findAll());
    }

	@Override
	public Optional<com.example.demo.models.registration> registrationdataByid(Integer id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public String registrations1(List<com.example.demo.models.registration> re) {
		// TODO Auto-generated method stub
		return null;
	}
}
