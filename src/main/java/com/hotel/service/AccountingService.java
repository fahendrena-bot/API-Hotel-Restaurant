package com.hotel.service;

import com.hotel.entity.Product;
import com.hotel.repository.ProductRepository;
import com.hotel.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AccountingService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ProductRepository productRepository;

    public Map<String, Object> dashboard() {

        Map<String, Object> data = new HashMap<>();

        long totalReservations =
                reservationRepository.count();

        List<Product> products =
                productRepository.findAll();

        data.put("totalReservations",
                totalReservations);

        data.put("products",
                products);

        return data;
    }
}
