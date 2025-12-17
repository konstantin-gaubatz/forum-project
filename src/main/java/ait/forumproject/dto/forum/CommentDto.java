package ait.forumproject.dto.forum;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto {

    private String userName;
    private String message;
    private LocalDateTime dateCreated;
    private Long likes;
}
