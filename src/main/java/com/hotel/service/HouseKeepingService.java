package com.hotel.service;

import com.hotel.entity.Product;
import com.hotel.entity.Room;
import com.hotel.repository.ProductRepository;
import com.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HouseKeepingService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ProductRepository productRepository;

    public String cleanRoom(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new RuntimeException("Chambre introuvable"));

        replaceProduct("Gel douche");
        replaceProduct("Papier hygiénique");
        replaceProduct("Pantoufle");
        replaceProduct("Brosse à dent");

        room.setCleanStatus("PROPRE");

        room.setStatus("LIBRE");

        roomRepository.save(room);

        return "Chambre nettoyée avec succès";
    }

    private void replaceProduct(String productName) {

        Product product = productRepository.findByName(productName);

        if(product == null) {
            throw new RuntimeException(
                    "Produit introuvable : " + productName);
        }

        if(product.getQuantity() <= 0) {
            throw new RuntimeException(
                    "Stock insuffisant pour : " + productName);
        }

        product.setQuantity(product.getQuantity() - 1);

        productRepository.save(product);
    }
}
