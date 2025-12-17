package ait.forumproject.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Entity
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @Column(name = "username")
    private String userName;
    @Column(name = "message", columnDefinition = "TEXT")
    private String message;
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    @Column(name = "likes")
    private long likes;
    @Setter
    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    public Comment(String user, String message) {
        this.userName = user;
        this.message = message;
    }

    public void addLike() {
        likes++;
    }
}
