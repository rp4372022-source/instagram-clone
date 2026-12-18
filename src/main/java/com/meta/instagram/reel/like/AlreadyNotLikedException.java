package com.meta.instagram.reel.like;

public class AlreadyNotLikedException extends RuntimeException {
    public AlreadyNotLikedException(String message) {
        super(message);
    }
}
