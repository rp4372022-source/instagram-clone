package com.meta.instagram.user.follow;

import com.meta.instagram.user.User;
import com.meta.instagram.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FollowService {

    private final FollowRepo followRepo;
    private final UserService userService;

        @Transactional
        public void addFollow(FollowRequest request){
            if(followRepo.existsByFollower_userIdAndFollowing_userId(request.followerId(),request.followingId())){
                throw new AlreadyFollowedException("Already following to id : "+request.followingId());
            }

            User follower = userService.getUserById(request.followerId());
            User following = userService.getUserById(request.followingId());

            follower.setFollowingCount(follower.getFollowingCount()+1);
            following.setFollowersCount(following.getFollowersCount()+1);

            followRepo.save(new Follow(follower, following));
            userService.updateUserByEntity(follower);
            userService.updateUserByEntity(following);
        }

    public void removeFollow(Long id){
        Follow follow = followRepo.findById(id)
                .orElseThrow(()->new FollowNotFoundException("No such follow found at id "+id));
        followRepo.delete(follow);
    }

    public List<FollowResponse> getFollowersListById(Long id){
        return followRepo.findAll()
                .stream()
                .filter(e -> Objects.equals(e.getFollowing().getUserId(),id))
                .map(this::toFollowerResponse)
                .toList();
    }

    public List<FollowResponse> getFollowingListById(Long id){
        return followRepo.findAll()
                .stream()
                .filter(e -> Objects.equals(e.getFollower().getUserId(),id))
                .map(this::toFollowingResponse)
                .toList();
    }

    public FollowResponse toFollowerResponse(Follow follow){
        return new FollowResponse(
                follow.getId(),
                follow.getFollower().getUserId(),
                follow.getFollower().getUserName());
    }

    public FollowResponse toFollowingResponse(Follow follow){
        return new FollowResponse(
                follow.getId(),
                follow.getFollowing().getUserId(),
                follow.getFollowing().getUserName());
    }
}
