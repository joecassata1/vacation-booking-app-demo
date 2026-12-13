package com.vacationbooking.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "vacations")
public class Vacation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    @EqualsAndHashCode.Include
    private Long id;
    private String vacation_title;
    private String description;
    @Column(name = "travel_fare_price")
    private BigDecimal travel_price;
    @Column(name = "image_url")
    private String image_URL;
    private Date create_date;
    private Date last_update;
    @OneToMany(mappedBy = "vacation")
    private Set<Excursion> excursions;
}
