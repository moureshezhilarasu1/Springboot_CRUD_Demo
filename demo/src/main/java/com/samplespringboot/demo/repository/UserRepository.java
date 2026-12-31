package com.samplespringboot.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samplespringboot.demo.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}
