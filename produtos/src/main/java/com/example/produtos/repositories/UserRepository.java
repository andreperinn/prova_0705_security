package com.example.produtos.repositories;

import com.example.produtos.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository <User, Long> {

    UserDetails findByLogin (String role);
}
