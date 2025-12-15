package ait.forumproject.service;

import ait.forumproject.dao.CommentRepository;
import ait.forumproject.dao.PostRepository;
import ait.forumproject.dao.TagRepository;
import ait.forumproject.dto.CommentPayloadDto;
import ait.forumproject.dto.PostDto;
import ait.forumproject.dto.PostPayloadDto;
import ait.forumproject.exceptions.NotFoundException;
import ait.forumproject.model.Post;
import ait.forumproject.model.Tag;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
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
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    @Transactional
    public void addLike(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(NotFoundException::new);
        post.addLike();
    }

    @Override
    public List<PostDto> findPostsByAuthor(String author) {
        return List.of();
    }

    @Override
    public PostDto addComment(Long postId, String commenter, CommentPayloadDto commentPayloadDto) {
        return null;
    }

    @Override
    public PostDto deletePostById(Long postId) {
        return null;
    }

    @Override
    public List<PostDto> findPostsByTags(List<String> tags) {
        return List.of();
    }

    @Override
    public List<PostDto> findPostsByPeriod(LocalDate dateFrom, LocalDate dateTo) {
        return List.of();
    }

    @Override
    public PostDto updatePost(Long postId, PostPayloadDto postPayloadDto) {
        return null;
    }
}
