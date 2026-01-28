package com.furniture.user.repository;

import com.furniture.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo  extends JpaRepository <UserEntity, Long> {
}
