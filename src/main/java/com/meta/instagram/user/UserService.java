package com.meta.instagram.user;

import com.meta.instagram.exception.UserException;
import com.meta.instagram.user.dto.UserLoginRequest;
import com.meta.instagram.user.dto.UserProfileResponse;
import com.meta.instagram.user.dto.UserRegisterRequest;
import com.meta.instagram.user.exception.InvalidUserPasswordException;
import com.meta.instagram.user.exception.UserNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepo userRepo;
    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    public UserProfileResponse add(UserRegisterRequest userRegisterRequest){
        //check if username already exist
        boolean isAnyOne = userRepo.existsByUserName(userRegisterRequest.userName());
        if(isAnyOne){
            throw new UserException("Username already exists with name : "+userRegisterRequest.userName());
        }

        //add user
        User user = userRepo.save(toUser(userRegisterRequest));

        return toUserProfileResponse(user);
    }

    public UserProfileResponse get(Long id){
        User user = userRepo.findById(id).orElseThrow(
                () -> new UserNotFoundException("No user exist with id : "+id)
        );
        return toUserProfileResponse(user);
    }

    public List<UserProfileResponse> getAll() {
        return userRepo.findAll().stream()
                .map(this::toUserProfileResponse)
                .toList();
    }

    //method for reel
    public User getUserByUsername(String userName){
        return userRepo.findByUserName(userName).orElseThrow( //orElse only work on Optional
                () -> new UserException("No user found with name "+ userName));
    }

    public User getReferenceById(long id) {
        if(!userRepo.existsById(id)){
            throw new UserNotFoundException("User not exist with id : "+id);
        }
        return userRepo.getReferenceById(id);
    }

    //helper methods to map
    public User toUser(UserRegisterRequest userRegisterRequest){
        return new User(
                userRegisterRequest.userName(),
                userRegisterRequest.userPassword(),
                0L,
                0L,
                userRegisterRequest.bio()
        );
    }

    public UserProfileResponse toUserProfileResponse(User user){
        return new UserProfileResponse(
                user.getUserId(),
                user.getUserName(),
                user.getBio().isEmpty() ? "" : user.getBio(),
                user.getFollowingCount(),
                user.getFollowersCount()
        );
    }

    public void verify(long id) {
        if(!userRepo.existsById(id)){
            throw new UserNotFoundException("No user found with id :"+id);
        };
    }

    public UserProfileResponse login(@Valid UserLoginRequest request) {
        User user = userRepo.findByUserName(request.userName()).orElseThrow(
                () -> new UserNotFoundException("No user found with user name : "+request.userName())
        );

        //verify password
        if(!request.userPassword().equals(user.getUserPassword())){
            throw new InvalidUserPasswordException("Invalid password for username : "+request.userName());
        }

        return toUserProfileResponse(user);
    }
}
