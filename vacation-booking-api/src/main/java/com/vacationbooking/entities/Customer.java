package com.vacationbooking.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.Set;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    @EqualsAndHashCode.Include
    private Long id;
    @NotBlank(message = "is required")
    @Size(min = 2, message = "must be at least 2 characters")
    @Column(name = "customer_first_name")
    private String firstName;
    @NotBlank(message = "is required")
    @Size(min = 2, message = "must be at least 2 characters")
    @Column(name = "customer_last_name")
    private String lastName;
    @NotBlank(message = "is required")
    private String address;
    @NotBlank(message = "is required")
    private String postal_code;
    @NotBlank(message = "is required")
    private String phone;
    @CreationTimestamp
    private Date create_date;
    @UpdateTimestamp
    private Date last_update;
    @ManyToOne
    @JoinColumn(name = "division_id")
    private Division division;
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private Set<Cart> carts;
}
