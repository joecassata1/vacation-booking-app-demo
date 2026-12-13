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
@Table(name = "excursions")
public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id")
    @EqualsAndHashCode.Include
    private Long id;
    private String excursion_title;
    private BigDecimal excursion_price;
    @Column(name = "image_url")
    private String image_URL;
    private Date create_date;
    private Date last_update;
    @ManyToOne
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;
    @ManyToMany(mappedBy = "excursions")
    private Set<CartItem> cartitems;
}
