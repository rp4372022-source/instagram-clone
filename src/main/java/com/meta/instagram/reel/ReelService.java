package com.meta.instagram.reel;

import com.meta.instagram.reel.dto.AddNewReelRequest;
import com.meta.instagram.reel.dto.ReelResponse;
import com.meta.instagram.user.User;
import com.meta.instagram.user.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ReelService {
    private final ReelRepo reelRepo;
    private final UserService userService;

    ReelService(ReelRepo reelRepo,UserService userService){
        this.reelRepo = reelRepo;
        this.userService = userService;
    }

    //CRUD
    public ReelResponse addNewReel(AddNewReelRequest newReelRequest){
        User user = userService.getUserByUserId(newReelRequest.userId());

        String uuid = UUID.randomUUID().toString();

        String storage = "D/projects/media";
        StringBuilder url = new StringBuilder();
        url.append(storage);
        StringBuilder tempPath = new StringBuilder();
        tempPath.append(storage)
                .append("/")
                .append(user.getUserId())
                .append("/")
                .append(uuid)
                .append(".mp4");
        url.append(tempPath);
        //creating and saving reel
        Reel reel = new Reel(
                user,
                newReelRequest.caption(),
                url.toString(),
                0L
        );

        //returning reel response
        Reel createdReel = reelRepo.save(reel);
        return new ReelResponse(newReelRequest.userId(), createdReel.getReelCaption(), createdReel.getReelURL(), createdReel.getLikesCount());
    }
    public void updateReel(Reel reel){
        reelRepo.save(reel);//same cuz it checks anyway
    }
    public Reel getReel(long id){
        return reelRepo.findByReelId(id);
    }
    public Reel deleteReel(long id){
        return reelRepo.deleteByReelId(id);
    }

    public List<Reel> getAllReels() {
        return reelRepo.findAll();
    }
}
