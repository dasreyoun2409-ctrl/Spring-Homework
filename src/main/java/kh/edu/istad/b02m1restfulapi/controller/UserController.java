package kh.edu.istad.b02m1restfulapi.controller;


import kh.edu.istad.b02m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.b02m1restfulapi.dto.UserResponse;
import kh.edu.istad.b02m1restfulapi.dto.UserUpDateRequest;
import kh.edu.istad.b02m1restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PatchMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpDateRequest userUpDateRequest
            ){
        return userService.updateById(id, userUpDateRequest);
    }


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBtId(@PathVariable UUID id){
        userService.deleteById(id);
    }

    @ResponseStatus(HttpStatus.CREATED) // customize response status code
    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }


    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id);
    }
}