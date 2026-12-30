package com.friendlyNeighbours.repositories;

import com.friendlyNeighbours.data.models.Tenant;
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
        User user = new Tenant(null, "Test User", email, "1234", null, "12A");
        return user;
    }

    @Test
    void save_assignsId() {
        User saved = repo.save(createUser("a@mail.com"));
        assertEquals("1", saved.getUserId());
        assertEquals(1, repo.count());
    }

    @Test
    void findById_found() {
        repo.save(createUser("a@mail.com"));
        assertNotNull(repo.findById("1"));
    }

    @Test
    void findById_notFound_returnsNull() {
        assertNull(repo.findById("99"));
    }

    @Test
    void findAll_returnsAll() {
        repo.save(createUser("a@mail.com"));
        repo.save(createUser("b@mail.com"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void findByEmail_found() {
        repo.save(createUser("a@mail.com"));
        assertNotNull(repo.findByEmail("a@mail.com"));
    }

    @Test
    void findByEmail_notFound_returnsNull() {
        assertNull(repo.findByEmail("x@mail.com"));
    }

    @Test
    void deleteById_removes() {
        repo.save(createUser("a@mail.com"));
        repo.deleteById("1");
        assertEquals(0, repo.count());
    }
}