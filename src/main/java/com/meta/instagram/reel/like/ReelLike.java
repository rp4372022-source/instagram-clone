package com.meta.instagram.reel.like;

import com.meta.instagram.reel.Reel;
import com.meta.instagram.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reellike")
@NoArgsConstructor
@Getter
@Setter
public class ReelLike{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reel_id",nullable = false)
    private Reel reel;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public ReelLike(Reel reel, User user) {
        this.reel = reel;
        this.user = user;
    }
}
