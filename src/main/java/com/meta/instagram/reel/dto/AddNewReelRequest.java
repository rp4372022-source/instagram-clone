package com.meta.instagram.reel.dto;

import jakarta.validation.constraints.*;

public record AddNewReelRequest(
        @NotNull
        @Positive(message = "id cannot be negative")
        long userId,
        @Size(max = 2200, message = "caption cannot exceeds 2200 characters")
        String caption
) {
}
