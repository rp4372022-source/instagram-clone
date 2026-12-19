package com.meta.instagram.reel.like;

import com.meta.instagram.reel.Reel;
import com.meta.instagram.reel.ReelService;
import com.meta.instagram.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReelLikeService {

    private final ReelService reelService;
    private final ReelLikeRepo repo;
    private final UserService userService;

    @Transactional
    public void IncrementLikesCount(LikeRequest request){

        Reel reel = reelService.getEntityById(request.reelId());
        // check if user has liked the reel
        if(repo.existsByReel_reelIdAndUser_userId(request.reelId(), request.likedByUserId())){
            throw new AlreadyLikedException("Already liked the reel with user id : "+ reel.getUser().getUserId());
        }
        reel.setLikesCount(reel.getLikesCount()+1);

        repo.save(new ReelLike(reel, userService.getUserById(request.likedByUserId())));
    }

    public void DecrementLikesCount(LikeRequest request){
        Reel reel = reelService.getEntityById(request.reelId());
        if(!repo.existsByReel_reelIdAndUser_userId(request.reelId(), request.likedByUserId())){
            throw new AlreadyNotLikedException("Already not liked the reel with user id : "+ request.likedByUserId());
        }
        reel.setLikesCount(reel.getLikesCount()-1);

        repo.delete(new ReelLike(reel, userService.getUserById(request.likedByUserId())));
    }
}
