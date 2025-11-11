package com.vti.SocialNetwork.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "image_url",length = 255)
    private String imageUrl;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserInfo author;

    @OneToMany(mappedBy = "post", cascade  = { CascadeType.MERGE, CascadeType.REMOVE })
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy = "post", cascade  = { CascadeType.MERGE, CascadeType.REMOVE })
    private List<Reaction> reactions = new ArrayList<>();

    @OneToMany(mappedBy = "post", cascade  = { CascadeType.MERGE, CascadeType.REMOVE })
    private List<Share> shares;

}
