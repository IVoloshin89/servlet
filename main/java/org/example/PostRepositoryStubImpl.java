package org.example;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

//@Repository
public class PostRepositoryStubImpl implements PostRepository {
    private final Map<Long, Post> storage = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Post> all() {
        return Collections.emptyList();
    }

    public Optional<Post> getById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            Post newPost = new Post(newId, post.getContent());
            storage.put(newId, newPost);
            return newPost;
        } else {
            storage.put(post.getId(), post);
            return post;
        }
    }

    public void removeById(long id) {
        if (storage.remove(id) == null) {
            throw new NoSuchElementException("Post with id" + id + "not found");
        }
    }
}
