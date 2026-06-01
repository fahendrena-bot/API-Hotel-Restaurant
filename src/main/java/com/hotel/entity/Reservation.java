package com.hotel.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Room room;

    public Room getRoom() { return room;}
    public void setRoom(Room room) {this.room=room;}

    private LocalDate checkIn;

    private LocalDate checkOut;

    private Integer nights;

    private Double total;
}
