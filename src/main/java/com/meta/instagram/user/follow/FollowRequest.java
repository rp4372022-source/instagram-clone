package com.meta.instagram.user.follow;

import jakarta.validation.constraints.NotNull;

public record FollowRequest(
        @NotNull
        Long followerId,

        @NotNull
        Long followingId
) {
}
