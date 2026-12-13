package com.meta.instagram.user;

import com.meta.instagram.exception.UserException;
import com.meta.instagram.user.dto.UserLoginRequest;
import com.meta.instagram.user.dto.UserProfileResponse;
import com.meta.instagram.user.dto.UserRegisterRequest;
import com.meta.instagram.user.exception.InvalidUserPasswordException;
import com.meta.instagram.user.exception.UserAlreadyExistsException;
import com.meta.instagram.user.exception.UserNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private JWTService jwtService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    private final UserRepo userRepo;
    private final AuthenticationManager authenticationManager;

    public UserService(UserRepo userRepo,AuthenticationManager authenticationManager){
        this.userRepo = userRepo;
        this.authenticationManager = authenticationManager;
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

    public void updateUserByEntity(User user){
        userRepo.save(user);
    }

    //helper methods to map
    public User toUser(UserRegisterRequest userRegisterRequest){
        String encryptedPassword = passwordEncoder.encode(
                userRegisterRequest.userPassword()
        );
        return new User(
                userRegisterRequest.userName(),
                encryptedPassword, // now password is hashed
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
    @Transactional //This wraps the entire method in a single transaction, ensuring that if anything fails—even response mapping—the database insert is rolled back.
    public UserProfileResponse register(UserRegisterRequest request){
        if(userRepo.existsByUserName(request.userName())){
            throw new UserAlreadyExistsException("User already exist with user name "+request.userName());
        }
        User user = toUser(request);

        return toUserProfileResponse(userRepo.save(user));
    }
    public String login(UserLoginRequest request) {
//        User user = userRepo.findByUserName(request.userName()).orElseThrow(
//                () -> new UserNotFoundException("No user found with user name : "+request.userName())
//        );
//
//        if(!passwordEncoder.matches(request.userPassword(), user.getUserPassword())){
//            throw new InvalidUserPasswordException("Invalid password for username : " + request.userName()+" "+user.getUserPassword());
//        }
//        return toUserProfileResponse(user);
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.userName(),
                        request.userPassword()
                )
        );

        //now the token generation part
        if(!auth.isAuthenticated()) {
//            throw new exception
        }
        return jwtService.generateToken(request.userName());
    }

    //for follow service
    public User getUserById(Long id){
        return userRepo.findById(id)
                .orElseThrow( () -> new UserNotFoundException("No user found with id : "+id));
    }
}
