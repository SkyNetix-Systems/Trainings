package com.skynetix.spring.auth.app.repositories;
import com.skynetix.spring.auth.app.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User , Integer> {

    Optional<User> findByEmail(String email);
}
