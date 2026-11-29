package com.meta.instagram.reel.dto;

public record ReelResponse(
        long userId,
        String reelCaption,
        String reelURL,
        Long likesCount
) {
}
