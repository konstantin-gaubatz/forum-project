package ait.forumproject.dao;

import ait.forumproject.model.Post;
import ait.forumproject.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByAuthor(String author);

    List<Post> findByDateCreatedBetween(LocalDateTime dateFrom, LocalDateTime dateTo);

    List<Post> findByTagsNameInIgnoreCase(List<String> tagNames);
}
