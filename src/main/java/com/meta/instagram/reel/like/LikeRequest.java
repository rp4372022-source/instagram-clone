package com.meta.instagram.reel.like;

import jakarta.validation.constraints.Positive;

public record LikeRequest(
        @Positive
        Long reelId,
        @Positive
        Long likedByUserId
) {
}
