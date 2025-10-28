package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "select*from users where email=:email", nativeQuery = true) //проверяем нет ли в бд пользователя с таким же email
    Optional<User> findByEmail(String email); // создаем свой метод

}
