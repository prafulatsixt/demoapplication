package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.ModelMapperConfig;
import com.example.demo.dto.requests.UserCreateRequestDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.UserModel;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/v1/users")
public class UserController {
  private UserService service;
  private ModelMapper modelmapper;

  public UserController(UserService service, ModelMapper modelmapper) {
    this.service = service;
    this.modelmapper = modelmapper;
  }

  @GetMapping
  public List<UserModel> listUsers() {
    List<UserModel> users = service.listUsers();
    return users;
  }

  @GetMapping("/{userId}")
  public UserModel getUser(@PathVariable Long userId) {
    UserModel user = service.getUser(userId).orElseThrow(() -> new ResourceNotFoundException("User Not Found Serr!"));
    return user;
  }

  @PostMapping
  @ResponseStatus(value = HttpStatus.CREATED)
  public UserModel addUser(@RequestBody UserCreateRequestDTO userCreate) {
    UserModel toCreateUser = modelmapper.map(userCreate, UserModel.class);
    UserModel createdUser = service.addUser(toCreateUser);
    return createdUser;
  }

}
