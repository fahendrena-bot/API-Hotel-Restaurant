package com.hotel.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    private String category;

    private Double price;

    private String status;
    public String getStatus() { return status;}
    public void setStatus(String status) {this.status=status;}

    private String cleanStatus;
    public String getCleanStatus() { return cleanStatus;}
    public void setCleanStatus(String cleanStatus) {this.cleanStatus=cleanStatus;}
}
