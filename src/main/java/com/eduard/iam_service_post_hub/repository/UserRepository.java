package com.eduard.iam_service_post_hub.repository;

import com.eduard.iam_service_post_hub.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
