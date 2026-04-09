package com.currencyConverter.CurrencyConverter.Repositories;

import com.currencyConverter.CurrencyConverter.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> findByUserEmail(String userEmail);
}
