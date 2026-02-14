package com.rentify.demo.Dao;


import com.rentify.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDao extends JpaRepository<User, Integer> {

   public Optional<User> findByUserName(String UserName);
}
