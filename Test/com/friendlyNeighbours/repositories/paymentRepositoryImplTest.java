package com.friendlyNeighbours.repositories;

import com.friendlyNeighbours.data.models.payment;
import com.friendlyNeighbours.data.repositories.paymentRepository;
import com.friendlyNeighbours.data.repositories.paymentRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class paymentRepositoryImplTest {

    private paymentRepository repo;

    @BeforeEach
    public void setUp() {
        repo = new paymentRepositoryImpl();
    }

    private payment createPayment(String status) {
        return new payment(5000, new Date(), status);
    }

    @Test
    public void save_addsPayment() {
        repo.save(createPayment("SUCCESS"));
        assertEquals(1, repo.count());
    }

    @Test
    public void findAll_returnsAll() {
        repo.save(createPayment("SUCCESS"));
        repo.save(createPayment("FAILED"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    public void findByStatus_returnsOnlyThatStatus() {
        repo.save(createPayment("SUCCESS"));
        repo.save(createPayment("SUCCESS"));
        repo.save(createPayment("FAILED"));
        assertEquals(2, repo.findByStatus("SUCCESS").size());
    }

    @Test
    public void findByStatus_notFound_returnsEmpty() {
        repo.save(createPayment("SUCCESS"));
        assertEquals(0, repo.findByStatus("PENDING").size());
    }

    @Test
    public void delete_removesPayment() {
        payment payment = createPayment("SUCCESS");
        repo.save(payment);
        repo.delete(payment);
        assertEquals(0, repo.count());
    }

    @Test
    public void count_empty_isZero() {
        assertEquals(0, repo.count());
    }
}