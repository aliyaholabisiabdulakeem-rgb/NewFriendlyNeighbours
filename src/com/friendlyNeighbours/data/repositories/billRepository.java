package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.bill;
import java.util.List;

public interface billRepository {

    void save(bill bill);

    List<bill> findAll();

    List<bill> findByMonth(String month);

    void delete(bill bill);

    long count();
}