package com.example.Customer.Feedback.repo;

import com.example.Customer.Feedback.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {

    User findByUsername(String username);
}
