package com.meta.instagram.user.follow;

public class AlreadyFollowedException extends RuntimeException {
    public AlreadyFollowedException(String message) {
        super(message);
    }
}
