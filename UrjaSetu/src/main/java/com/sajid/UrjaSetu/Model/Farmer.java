package com.sajid.UrjaSetu.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "farmers")
public class Farmer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String mobileNumber;
    private String address;
    private String upiId;
    private String bankAccount;

    @OneToMany(mappedBy = "farmer", cascade = CascadeType.ALL)
    private List<Waste> wastes;
}
