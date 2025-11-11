package com.vti.SocialNetwork.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "friends",uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "friend_id"}))
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Friend {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "friends_id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserInfo user;

    @ManyToOne
    @JoinColumn(name = "friend_id", nullable = false,updatable = false)
    private UserInfo friend;

}
