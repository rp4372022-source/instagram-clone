package com.meta.instagram.user.follow;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/follow")
public class FollowController {

    private final FollowService service;

    @PostMapping("/")
    ResponseEntity<Void> add(@Valid @RequestBody FollowRequest followRequest){
        service.addFollow(followRequest);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> remove(@PathVariable Long id){
        service.removeFollow(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getfollowers/{id}")
    ResponseEntity<List<FollowResponse>> getFollowers(@PathVariable Long id){
        return ResponseEntity.ok(service.getFollowersListById(id));
    }

    @GetMapping("/getfollowing/{id}")
    ResponseEntity<List<FollowResponse>> getFollowing(@PathVariable Long id){
        return ResponseEntity.ok(service.getFollowingListById(id));
    }
}
