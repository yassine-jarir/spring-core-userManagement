package com.userManagement.repository;

import com.userManagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> { // spring data interface provide cruds

    boolean existsByEmail(String email);

}