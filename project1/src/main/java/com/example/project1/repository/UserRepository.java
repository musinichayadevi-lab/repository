package com.example.project1.repository;


import com.example.project1.Entity.UserEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    UserEntity findByEmailAndPasswordAndRole(String email, String password, String role);
    boolean existsByEmail(String email);
	UserEntity save(UserEntity user);
}
