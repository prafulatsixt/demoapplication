package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
  private UserRepository repo;

  public UserService(UserRepository repo) {
    this.repo = repo;
  }

  public String getName(Long id) {
    UserModel user = repo.getById(id);
    return user.getName();
  }

  public String getAddress(Long id) {
    UserModel user = repo.getById(id);
    return user.getAddress();
  }

  public Optional<UserModel> getUser(Long id) {
    Optional<UserModel> user = repo.findById(id);
    return user;
  }

  public List<UserModel> listUsers() {
    List<UserModel> users = repo.findAll();
    return users;
  }

  public UserModel addUser(UserModel user) {
    UserModel createdUser = repo.save(user);
    return createdUser;
  }

}
