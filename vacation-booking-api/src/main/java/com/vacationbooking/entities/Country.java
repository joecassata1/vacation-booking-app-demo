package com.vacationbooking.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "countries")
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")
    @EqualsAndHashCode.Include
    private Long id;
    @Column(name = "country")
    private String country_name;
    private Date create_date;
    private Date last_update;
    @OneToMany(mappedBy = "country")
    private Set<Division> divisions;
}


