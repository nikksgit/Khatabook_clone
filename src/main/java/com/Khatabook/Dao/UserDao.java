package com.Khatabook.Dao;

import com.Khatabook.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDao extends JpaRepository <User, Long>{
    Optional<User> findByUserName(String userName);
    Optional<User> findByMobileNumber(String MobileNumber);
    boolean existsByUserName(String userName);
    boolean existsByMobileNumber(String MobileNumber);
}
