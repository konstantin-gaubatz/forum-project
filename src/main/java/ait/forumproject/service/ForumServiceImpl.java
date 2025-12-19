package ait.forumproject.service;

import ait.forumproject.dao.CommentRepository;
import ait.forumproject.dao.PostRepository;
import ait.forumproject.dao.TagRepository;
import ait.forumproject.dto.forum.CommentPayloadDto;
import ait.forumproject.dto.forum.PostDto;
import ait.forumproject.dto.forum.PostPayloadDto;
import ait.forumproject.exceptions.NotFoundException;
import ait.forumproject.model.Comment;
import ait.forumproject.model.Post;
import ait.forumproject.model.Tag;
import ait.forumproject.service.logging.PostLogger;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
// @Slf4j(topic = "Forum Service")
public class ForumServiceImpl implements ForumService {

    private final PostRepository postRepository;
    private final TagRepository tagRepository;
    private final CommentRepository commentRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public PostDto addPost(String author, PostPayloadDto postPayloadDto) {
        Set<String> tagNames = postPayloadDto.getTags() != null
                ? new HashSet<>(postPayloadDto.getTags())
                : Set.of();

        Post post = new Post(postPayloadDto.getTitle(), postPayloadDto.getContent(), author, tagNames);

        for (String tagName : tagNames) {
            Tag tag = tagRepository.findById(tagName)
                    .orElseGet(() -> tagRepository.save(new Tag(tagName)));
            post.addTag(tag);
        }

        post = postRepository.save(post);
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    public PostDto findPostById(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);
        // log.info("Retrieved post with ID: {}", postId);
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    @Transactional
    @PostLogger
    public void addLike(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);
        post.addLike();
    }

    @Override
    public List<PostDto> findPostsByAuthor(String author) {
        List<Post> posts = postRepository.findByAuthor(author);
        return posts.stream()
                .map(post -> modelMapper.map(post, PostDto.class))
                .toList();
    }

    @Override
    @Transactional
    public PostDto addComment(Long postId, String commenter, CommentPayloadDto commentPayloadDto) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);
        Comment comment = new Comment(commenter, commentPayloadDto.getMessage());
        comment.setPost(post);
        commentRepository.save(comment);
        // post.addComment(comment);
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    @Transactional
    public PostDto deletePostById(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);
        // commentRepository.deleteAll(post.getComments()); Можно либо так, либо через каскад в сущности поста.
        postRepository.delete(post);
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    public List<PostDto> findPostsByTags(List<String> tags) {
        List<Post> posts = postRepository.findByTagsNameInIgnoreCase(tags);
        return posts.stream()
                .map(post -> modelMapper.map(post, PostDto.class))
                .toList();
    }

    @Override
    public List<PostDto> findPostsByPeriod(LocalDate dateFrom, LocalDate dateTo) {
        LocalDateTime start = dateFrom.atStartOfDay();
        LocalDateTime end = dateTo.atTime(LocalTime.MAX);
        List<Post> posts = postRepository.findByDateCreatedBetween(start, end);
        return posts.stream()
                .map(post -> modelMapper.map(post, PostDto.class))
                .toList();
    }

    @Override
    @Transactional
    @PostLogger
    public PostDto updatePost(Long postId, PostPayloadDto postPayloadDto) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);

        if (postPayloadDto.getTitle() != null && !postPayloadDto.getTitle().equals(post.getTitle())) {
            post.setTitle(postPayloadDto.getTitle());
        }

        if (postPayloadDto.getContent() != null && !postPayloadDto.getContent().equals(post.getContent())) {
            post.setContent(postPayloadDto.getContent());
        }

        if (postPayloadDto.getTags() != null) {
            for (String tagName : postPayloadDto.getTags()) {
                Tag tag = tagRepository.findById(tagName).orElseGet(() -> tagRepository.save(new Tag(tagName)));
                post.addTag(tag);
            }
        }
        return modelMapper.map(post, PostDto.class);
    }
}
