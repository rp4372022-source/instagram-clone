package com.meta.instagram.user.follow;

import org.springframework.data.jpa.repository.JpaRepository;

interface FollowRepo extends JpaRepository<Follow, Long> {

    boolean existsByFollower_userIdAndFollowing_userId(Long followerId,Long followingId);
}
