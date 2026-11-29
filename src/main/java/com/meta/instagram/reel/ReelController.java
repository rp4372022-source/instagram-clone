package com.meta.instagram.reel;

import com.meta.instagram.reel.dto.AddNewReelRequest;
import com.meta.instagram.reel.dto.ReelResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reel")
public class ReelController {
    private ReelService reelService;

    public  ReelController(ReelService reelService){
        this.reelService = reelService;
    }

    @PostMapping("/add")
    public ResponseEntity<ReelResponse> add(@Valid @RequestBody AddNewReelRequest reelRequest){
        ReelResponse createdReel = reelService.addNewReel(reelRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReel);
    }

}
