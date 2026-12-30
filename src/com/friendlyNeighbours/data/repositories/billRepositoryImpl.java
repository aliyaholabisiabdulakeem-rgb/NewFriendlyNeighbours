package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.bill;
import java.util.ArrayList;
import java.util.List;

public class billRepositoryImpl implements billRepository {

    private final List<bill> bills = new ArrayList<>();

    @Override
    public void save(bill bill) {
        bills.add(bill);
    }

    @Override
    public List<bill> findAll() {
        return bills;
    }

    @Override
    public List<bill> findByMonth(String month) {
        List<bill> result = new ArrayList<>();
        for (bill bill : bills) {
            if (bill.getMonth().equalsIgnoreCase(month)) {
                result.add(bill);
            }
        }
        return result;
    }

    @Override
    public void delete(bill bill) {
        bills.remove(bill);
    }

    @Override
    public long count() {
        return bills.size();
    }
}