package com.example.demo.service;

public interface UserService {
    String getUserById(Long id);
    void deleteUser(Long id);
}