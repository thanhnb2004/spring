package com.vti.SocialNetwork.backend.entity;



import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import lombok.*;

@Entity
@Table(name = "conversations")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "is_group", nullable = false)
    private Boolean isGroup = false;

    @Column(length = 255)
    private String title;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "conversation", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<ConversationMember> members;

    @OneToMany(mappedBy = "conversation", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Message> messages;


}




