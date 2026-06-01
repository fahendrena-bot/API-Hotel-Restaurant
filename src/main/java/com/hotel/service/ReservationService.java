package com.hotel.service;

import com.hotel.entity.*;
import com.hotel.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    public Reservation reserve(Reservation reservation) {

        Room room = reservation.getRoom();

        if(!room.getCleanStatus().equals("PROPRE")) {
            throw new RuntimeException("Chambre non propre");
        }

        room.setStatus("OCCUPEE");

        roomRepository.save(room);

        consumeProduct("Gel douche");
        consumeProduct("Papier hygiénique");
        consumeProduct("Pantoufle");
        consumeProduct("Brosse à dent");

        return reservationRepository.save(reservation);
    }

    private void consumeProduct(String name) {

        Product product = productRepository.findByName(name);

        product.setQuantity(product.getQuantity() - 1);

        productRepository.save(product);
    }
}
