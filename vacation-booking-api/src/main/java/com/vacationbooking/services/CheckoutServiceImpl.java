package com.vacationbooking.services;

import com.vacationbooking.dao.CustomerRepository;
import com.vacationbooking.entities.Cart;
import com.vacationbooking.entities.CartItem;
import com.vacationbooking.entities.Customer;
import com.vacationbooking.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // retrieve the cart info
        Cart cart = purchase.getCart();
        cart.setId(null);

        // generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        cart.setStatus(StatusType.ordered);

        // populate cart with cartItems
        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item -> {
            item.setId(null);
            item.setCart(cart);
            cart.getCartItem().add(item);
        });

        // populate customer with cart
        Customer customer = purchase.getCustomer();
        cart.setCustomer(customer);
        if (customer.getCarts() == null) {
            customer.setCarts(new java.util.HashSet<>());
        }
        customer.getCarts().add(cart);

        // save to the database
        customerRepository.save(customer);
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
