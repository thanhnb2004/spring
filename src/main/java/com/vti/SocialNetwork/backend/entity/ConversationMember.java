package com.vti.SocialNetwork.backend.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "conversation_members",
        uniqueConstraints = @UniqueConstraint(
                columnNames = { "conversation_id", "user_id" }
        )
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConversationMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserInfo user;
}
