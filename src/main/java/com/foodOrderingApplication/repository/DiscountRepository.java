package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.Discount;

import java.util.List;
import java.util.Optional;

public class DiscountRepository extends BaseRepository<Discount>{
    private static final String FILE_PATH = "data/discount.dat";
    public DiscountRepository() {
        super(FILE_PATH);
    }

    @Override
    public Optional<Discount> findById(Long id) {
        return data.stream().filter(d -> ((Discount) d).getId() == id).findFirst();
    }

    public List<Discount> findApplicable(double orderTotal) {
        return data.stream()
                .filter(d -> d.getMinimumAmount() <= orderTotal)
                .toList();
    }
}
