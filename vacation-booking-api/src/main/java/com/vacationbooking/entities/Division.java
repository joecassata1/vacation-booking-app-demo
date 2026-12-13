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
@Table(name = "divisions")
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    @EqualsAndHashCode.Include
    private Long id;
    @Column(name = "division")
    private String division_name;
    private Date create_date;
    private Date last_update;
    private Long country_id;
    @ManyToOne
    @JoinColumn(name = "country_id", insertable = false, updatable = false)
    private Country country;
    @OneToMany(mappedBy = "division")
    private Set<Customer> customers;
}
