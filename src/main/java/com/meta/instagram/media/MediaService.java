package com.meta.instagram.media;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MediaService {
    public String buildPath(Long userId){
        String uuid = UUID.randomUUID().toString();

        return userId+"/"+uuid+".mp4";
    }
}
