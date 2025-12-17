package ait.forumproject.service;

import ait.forumproject.dto.forum.CommentPayloadDto;
import ait.forumproject.dto.forum.PostDto;
import ait.forumproject.dto.forum.PostPayloadDto;

import java.time.LocalDate;
import java.util.List;

public interface ForumService {

    PostDto addPost(String author, PostPayloadDto postPayloadDto);

    PostDto findPostById(Long postId);

    void addLike(Long postId);

    List<PostDto> findPostsByAuthor(String author);

    PostDto addComment(Long postId, String commenter, CommentPayloadDto commentPayloadDto);

    PostDto deletePostById(Long postId);

    List<PostDto> findPostsByTags(List<String> tags);

    List<PostDto> findPostsByPeriod(LocalDate dateFrom, LocalDate dateTo);

    PostDto updatePost(Long postId, PostPayloadDto postPayloadDto);
}
