package com.thejupiter.charpters.repository;

import com.thejupiter.charpters.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}