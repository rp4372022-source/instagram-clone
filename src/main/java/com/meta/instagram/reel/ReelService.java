package com.meta.instagram.reel;

import com.meta.instagram.media.MediaService;
import com.meta.instagram.reel.dto.AddNewReelRequest;
import com.meta.instagram.reel.dto.ReelResponse;
import com.meta.instagram.reel.dto.UpdateReelRequest;
import com.meta.instagram.user.User;
import com.meta.instagram.user.UserService;

import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Service;

import java.util.List;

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
        // getting lightweight proxy
        User user = userService.getReferenceById(newReelRequest.userId());
        //generating path
        String path = mediaService.buildPath(user.getUserId());
        //creating and saving reel
        Reel reel = toReel(user, newReelRequest,path);

        // saving and returning reel response
        Reel createdReel = reelRepo.save(reel);
        return toReelResponse(createdReel);
    }

    public ReelResponse updateReel(UpdateReelRequest request){
        //verifying user
        userService.verify(request.userId());
        Reel reel = reelRepo.findById(request.reelId()).orElseThrow(
                () -> new ReelNotFoundException("No reel found with id : "+request.reelId())
        );
        reel = reelRepo.save(reel);//same cuz it checks anyway

        return toReelResponse(reel);
    }

    public ReelResponse getReel(long id){
        Reel reel =  reelRepo.findById(id).orElseThrow(
                () -> new ReelNotFoundException("No reel found with id :"+id)
        );

        return toReelResponse(reel);
    }

    public ReelResponse deleteReel(long id){
        Reel reel = reelRepo.findById(id).orElseThrow(
                () -> new ReelNotFoundException("No reel found with id : "+id)
        );
        reelRepo.deleteById(id);
        return toReelResponse(reel);
    }

    public List<ReelResponse> getAllReels() {

        return reelRepo.findAll().stream()
                .map(this::toReelResponse)
                .toList();
    }

    // helper methods
    public Reel toReel(User user, AddNewReelRequest reelRequest,String url){
        return new Reel(
                user,
                reelRequest.caption() == null ? "": reelRequest.caption(),
                url,
                0L
        );
    }

    public ReelResponse toReelResponse(Reel reel){
        return new ReelResponse(
                reel.getUser().getUserId(),
                reel.getReelId(),
                reel.getReelCaption(),
                reel.getReelURL(),
                reel.getLikesCount()
        );
    }

    public Reel getEntityById(Long id) {
        return reelRepo.findById(id).orElseThrow( () -> new ReelNotFoundException("No reel found with id : "+id));
    }
}
