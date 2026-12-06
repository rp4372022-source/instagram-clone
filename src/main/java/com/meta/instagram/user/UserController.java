package com.meta.instagram.user;

import com.meta.instagram.user.dto.UserLoginRequest;
import com.meta.instagram.user.dto.UserProfileResponse;
import com.meta.instagram.user.dto.UserRegisterRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/add")
    public ResponseEntity<HttpStatus> addUser(@Valid @RequestBody UserRegisterRequest userRegisterRequest){
        userService.add(userRegisterRequest);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserProfileResponse> get(@NotNull @Positive @PathVariable long id){
        return new ResponseEntity<>(userService.get(id), HttpStatus.OK);
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<UserProfileResponse>> getAllUserProfiles(){
        return new ResponseEntity<>(userService.getAll(), HttpStatus.OK);
    }

    //for login
    @PostMapping("/login")
//    public ResponseEntity<UserProfileResponse> login(@Valid @RequestBody UserLoginRequest request){
    public ResponseEntity<String> login(@Valid @RequestBody UserLoginRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(userService.login(request));

    }

    //for login
    @PostMapping("/register")
    public ResponseEntity<UserProfileResponse> register(@Valid @RequestBody UserRegisterRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(userService.register(request));
    }
}
