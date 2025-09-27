package com.Proseca.Proseca.Full.Stack.repository;

import com.Proseca.Proseca.Full.Stack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
