package com.meta.instagram.media;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MediaService {
    private static final String storage = "D:/storage/media";
    public String buildPath(Long userId){
        String uuid = UUID.randomUUID().toString();

        return storage + "/" + userId + "/" + uuid + ".mp4";
    }
}
