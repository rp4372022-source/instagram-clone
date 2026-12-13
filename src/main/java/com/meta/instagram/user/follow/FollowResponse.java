package com.meta.instagram.user.follow;

public record FollowResponse(
        Long id,
        Long followingId,
        String followingName
) {
}
