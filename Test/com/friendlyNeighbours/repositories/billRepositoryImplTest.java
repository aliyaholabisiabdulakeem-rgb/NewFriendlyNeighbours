package com.friendlyNeighbours.repositories;

import com.friendlyNeighbours.data.models.bill;
import com.friendlyNeighbours.data.repositories.billRepository;
import com.friendlyNeighbours.data.repositories.billRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class billRepositoryImplTest {

    private billRepository repo;

    @BeforeEach
    public void setUp() {
        repo = new billRepositoryImpl();
    }

    private bill createBill(String month) {
        return new bill(month, 5000, new Date());
    }

    @Test
    public void save_addsBill() {
        repo.save(createBill("January"));
        assertEquals(1, repo.count());
    }

    @Test
    public void findAll_returnsAll() {
        repo.save(createBill("January"));
        repo.save(createBill("February"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    public void findByMonth_returnsOnlyThatMonth() {
        repo.save(createBill("January"));
        repo.save(createBill("January"));
        repo.save(createBill("February"));
        assertEquals(2, repo.findByMonth("January").size());
    }

    @Test
    public void findByMonth_notFound_returnsEmpty() {
        repo.save(createBill("January"));
        assertEquals(0, repo.findByMonth("March").size());
    }

    @Test
    public void delete_removesBill() {
        bill bill = createBill("January");
        repo.save(bill);
        repo.delete(bill);
        assertEquals(0, repo.count());
    }

    @Test
    public void count_empty_isZero() {
        assertEquals(0, repo.count());
    }
}