package com.meta.instagram.reel.dto;

public record ReelResponse(
        long userId,
        long reelId,    
        String reelCaption,
        String reelURL,
        Long likesCount
) {
}
