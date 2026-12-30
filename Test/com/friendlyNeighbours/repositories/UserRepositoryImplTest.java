package com.friendlyNeighbours.repositories;

import com.friendlyNeighbours.data.models.User;
import com.friendlyNeighbours.data.repositories.UserRepository;
import com.friendlyNeighbours.data.repositories.UserRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryImplTest {

    private UserRepository repo;

    @BeforeEach
    void setUp() {
        repo = new UserRepositoryImpl();
    }

    private User createUser(String email) {
        return new User(null, "Test User", email, "1234");
    }

    @Test
    void save_assignsId() {
        User saved = repo.save(createUser("a@mail.com"));
        assertNotNull(saved.getUserId());
        assertEquals(1, repo.count());
    }

    @Test
    void findById_found() {
        User saved = repo.save(createUser("a@mail.com"));
        User found = repo.findById(saved.getUserId());
        assertNotNull(found);
        assertEquals("a@mail.com", found.getEmail());
    }

    @Test
    void findById_notFound_returnsNull() {
        assertNull(repo.findById("999"));
    }

    @Test
    void findByEmail_found() {
        repo.save(createUser("a@mail.com"));
        assertNotNull(repo.findByEmail("a@mail.com"));
    }

    @Test
    void existsByEmail_trueAndFalse() {
        repo.save(createUser("a@mail.com"));
        assertTrue(repo.existsByEmail("a@mail.com"));
        assertFalse(repo.existsByEmail("b@mail.com"));
    }

    @Test
    void findAll_returnsAll() {
        repo.save(createUser("a@mail.com"));
        repo.save(createUser("b@mail.com"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void deleteById_removesUser() {
        User saved = repo.save(createUser("a@mail.com"));
        repo.deleteById(saved.getUserId());
        assertEquals(0, repo.count());
    }

    @Test
    void count_empty_isZero() {
        assertEquals(0, repo.count());
    }
}