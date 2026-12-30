package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.payment;
import java.util.List;

public interface paymentRepository {

    void save(payment payment);

    List<payment> findAll();

    List<payment> findByStatus(String status);

    void delete(payment payment);

    long count();
}