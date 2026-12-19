package com.meta.instagram.reel.like;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReelLikeRepo extends JpaRepository<ReelLike, Long> {

    boolean existsByReel_reelIdAndUser_userId(Long reelId, Long userId);
}
