package ait.forumproject.dto.forum;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PostPayloadDto {

    private String title;
    private List<String> tags;
    private String content;
}
