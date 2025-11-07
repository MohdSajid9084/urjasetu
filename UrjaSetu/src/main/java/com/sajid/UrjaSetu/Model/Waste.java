package com.sajid.UrjaSetu.Model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wastes")
public class Waste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private double quantity;
    private double pricePerKg;
    private String location;

    @ManyToOne
    @JoinColumn(name = "farmer_id")
    private Farmer farmer;
}
