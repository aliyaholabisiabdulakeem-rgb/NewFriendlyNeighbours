package com.friendlyNeighbours.repositories;

import com.friendlyNeighbours.data.models.payment;
import java.util.ArrayList;
import java.util.List;

public class paymentRepositoryImpl implements PaymentRepository {

    private final List<payment> payments = new ArrayList<>();

    @Override
    public void save(payment payment) {
        payments.add(payment);
    }

    @Override
    public List<payment> findAll() {
        return payments;
    }

    @Override
    public void delete(payment payment) {
        payments.remove(payment);
    }

    @Override
    public long count() {
        return payments.size();
    }
}