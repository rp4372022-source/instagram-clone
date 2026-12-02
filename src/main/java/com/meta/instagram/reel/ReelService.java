package com.meta.instagram.reel;

import com.meta.instagram.media.MediaService;
import com.meta.instagram.reel.dto.AddNewReelRequest;
import com.meta.instagram.reel.dto.ReelResponse;
import com.meta.instagram.user.User;
import com.meta.instagram.user.UserService;
import org.springframework.data.jpa.domain.AbstractAuditable_;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Service
public class ReelService {
    private final ReelRepo reelRepo;
    private final UserService userService;
    private final MediaService mediaService;

    ReelService(ReelRepo reelRepo, UserService userService, MediaService mediaService){
        this.reelRepo = reelRepo;
        this.userService = userService;
        this.mediaService = mediaService;
    }

    //CRUD
    public ReelResponse add(AddNewReelRequest newReelRequest){
        //verify user
        userService.verify(newReelRequest.userId());

        User user = userService.getReferenceById(newReelRequest.userId());

        String path = mediaService.buildPath(user.getUserId());

        //creating and saving reel
        Reel reel = new Reel(
                user,
                newReelRequest.caption(),
                path,
                0L
        );

        //returning reel response
        Reel createdReel = reelRepo.save(reel);
        return toReelResponse(createdReel);
    }
    public void updateReel(Reel reel){
        reelRepo.save(reel);//same cuz it checks anyway
    }
    public Reel getReel(long id){
        return reelRepo.findById(id).orElseThrow(
                () -> new ReelNotFoundException("No reel found with id :"+id)
        );
    }
    public Reel deleteReel(long id){
        return reelRepo.deleteById(id);
    }

    public List<Reel> getAllReels() {
        return reelRepo.findAll();
    }

//    public Reel ToReel(AddNewReelRequest reelRequest,String url){
//        return new Reel(
//                reelRequest.caption(),
//                reelRequest.userId(),
//                url
//        );
//    }
    public ReelResponse toReelResponse(Reel reel){
        return new ReelResponse(
                reel.getReelId(),
                reel.getReelCaption(),
                reel.getReelURL(),
                reel.getLikesCount()
        );
    }
}
