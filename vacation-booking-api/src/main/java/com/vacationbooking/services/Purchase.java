package com.vacationbooking.services;

import com.vacationbooking.entities.Cart;
import com.vacationbooking.entities.CartItem;
import com.vacationbooking.entities.Customer;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
