package kh.edu.istad.b02m1restfulapi.service;

import kh.edu.istad.b02m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.b02m1restfulapi.dto.UserResponse;
import kh.edu.istad.b02m1restfulapi.dto.UserUpDateRequest;
import kh.edu.istad.b02m1restfulapi.model.User;

import java.util.List;
import java.util.UUID;
public interface UserService {

    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    void deleteById(UUID id);

    UserResponse updateById(UUID id, UserUpDateRequest userUpDateRequest);


}
