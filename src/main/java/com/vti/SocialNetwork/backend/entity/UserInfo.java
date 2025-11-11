package com.vti.SocialNetwork.backend.entity;

import com.vti.SocialNetwork.backend.common.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "UserInfo")
@PrimaryKeyJoinColumn(name = "user_id")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfo extends User {

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", columnDefinition = "ENUM('male', 'female', 'other')")
    private Gender gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "bio", columnDefinition = "TEXT")
    private String bio;

    @Column(name = "cover_photo", length = 255)
    private String coverPhoto;

    @OneToMany(mappedBy = "user", cascade  = { CascadeType.MERGE, CascadeType.REMOVE })
    private List<Comment> comments;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<ConversationMember> members;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Friend> users;

    @OneToMany(mappedBy = "friend", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Friend> friends;

    @OneToMany(mappedBy = "sender", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<FriendRequest> senders;

    @OneToMany(mappedBy = "receiver", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<FriendRequest> receivers;

    @OneToMany(mappedBy = "sender", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Message> messages;

    @OneToMany(mappedBy = "author", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Post> posts;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Reaction> reactions;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<Share> shares;

}
