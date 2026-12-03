package com.meta.instagram.reel;

import com.meta.instagram.reel.dto.AddNewReelRequest;
import com.meta.instagram.reel.dto.ReelResponse;
import com.meta.instagram.reel.dto.UpdateReelRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reel")
public class ReelController {
    private ReelService reelService;

    public  ReelController(ReelService reelService){
        this.reelService = reelService;
    }

    @PostMapping("/add")
    public ResponseEntity<ReelResponse> add(@Valid @RequestBody AddNewReelRequest reelRequest){
        ReelResponse createdReel = reelService.add(reelRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReel);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ReelResponse> get(@Valid @PathVariable long id){
        ReelResponse reel = reelService.getReel(id);
        return ResponseEntity.status(HttpStatus.OK).body(reel);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<ReelResponse>> getAll(){
        List<ReelResponse> reelResponseList = reelService.getAllReels();
        return ResponseEntity.status(HttpStatus.OK).body(reelResponseList);
    }

    @PutMapping("/update")
    public ResponseEntity<ReelResponse> update(@Valid @RequestBody UpdateReelRequest request){
        ReelResponse reel = reelService.updateReel(request);
        return ResponseEntity.status(HttpStatus.OK).body(reel);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ReelResponse> delete(@Valid @PathVariable long id){
        ReelResponse reelResponse = reelService.deleteReel(id);
        return ResponseEntity.status(HttpStatus.OK).body(reelResponse);
    }
}
