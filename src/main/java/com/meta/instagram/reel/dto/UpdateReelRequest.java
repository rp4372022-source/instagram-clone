package com.meta.instagram.reel.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateReelRequest (
        @NotNull
        @PositiveOrZero
        long userId,
        @NotNull
        @PositiveOrZero
        long reelId,
        @NotNull
        String reelCaption
) {
}
