package ait.forumproject.controller;

import ait.forumproject.dto.forum.CommentPayloadDto;
import ait.forumproject.dto.forum.PostDto;
import ait.forumproject.dto.forum.PostPayloadDto;
import ait.forumproject.service.ForumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ForumController {

    private final ForumService forumService;

    @PostMapping("/forum/post/{author}")
    @ResponseStatus(HttpStatus.CREATED)
    public PostDto addPost(@PathVariable String author, @RequestBody PostPayloadDto postPayloadDto) {
        return forumService.addPost(author, postPayloadDto);
    }

    @GetMapping("/forum/post/{postId}")
    public PostDto findPostById(@PathVariable Long postId) {
        return forumService.findPostById(postId);
    }

    @PatchMapping("/forum/post/{postId}/like")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addLike(@PathVariable Long postId) {
        forumService.addLike(postId);
    }

    @GetMapping("/forum/posts/author/{author}")
    public List<PostDto> findPostsByAuthor(@PathVariable String author) {
        return forumService.findPostsByAuthor(author);
    }

    @PatchMapping("/forum/post/{postId}/comment/{commenter}")
    public PostDto addComment(@PathVariable Long postId, @PathVariable String commenter, @RequestBody CommentPayloadDto commentPayloadDto) {
        return forumService.addComment(postId, commenter, commentPayloadDto);
    }

    @DeleteMapping("/forum/post/{postId}")
    public PostDto deletePostById(@PathVariable Long postId) {
        return forumService.deletePostById(postId);
    }

    @GetMapping("/forum/posts/tags")
    public List<PostDto> findPostsByTags(@RequestParam List<String> tags) {
        return forumService.findPostsByTags(tags);
    }

    @GetMapping("/forum/posts/period")
    public List<PostDto> findPostsByPeriod(@RequestParam("dateFrom") LocalDate dateFrom, @RequestParam("dateTo") LocalDate dateTo) {
        return forumService.findPostsByPeriod(dateFrom, dateTo);
    }

    @PatchMapping("/forum/post/{postId}")
    public PostDto updatePost(@PathVariable Long postId, @RequestBody PostPayloadDto postPayloadDto) {
        return forumService.updatePost(postId, postPayloadDto);
    }
}
