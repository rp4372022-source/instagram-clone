package com.meta.instagram.reel.like;

import org.springframework.data.jpa.repository.JpaRepository;

interface ReelLikeRepo extends JpaRepository<ReelLike, Long> {
    boolean existsByReel_idANDUser_id(Long reelId, Long userId);
}
