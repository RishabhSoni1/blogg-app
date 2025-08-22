package com.example.blogapp.repositories;

import com.example.blogapp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserReposiory extends JpaRepository<User, Integer> {

}
