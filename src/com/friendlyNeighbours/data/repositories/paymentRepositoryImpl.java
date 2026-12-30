package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.payment;
import java.util.ArrayList;
import java.util.List;

public class paymentRepositoryImpl implements paymentRepository {

    private List<payment> payments = new ArrayList<>();

    @Override
    public void save(payment payment) {
        payments.add(payment);
    }

    @Override
    public List<payment> findAll() {
        return payments;
    }

    @Override
    public List<payment> findByStatus(String status) {
        List<payment> result = new ArrayList<>();
        for (payment payment : payments) {
            if (payment.getStatus().equalsIgnoreCase(status)) {
                result.add(payment);
            }
        }
        return result;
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