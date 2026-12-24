
package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.registration;

@Repository
public interface registration_repo extends JpaRepository<registration, Integer> {

    // Delete operations

    registration deleteByUsername(String username);

    registration deleteByMobilenumber(Long mobilenumber);

    // Fetch operations
    registration findByEmail(String email);

    registration findByUsername(String username);

}
