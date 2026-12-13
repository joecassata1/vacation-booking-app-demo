package com.vacationbooking.config;

import com.vacationbooking.dao.CustomerRepository;
import com.vacationbooking.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private CustomerRepository customerRepository;

    public DataSeeder(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (customerRepository.count() < 5) {
            Customer c1 = new Customer();
            c1.setFirstName("John");
            c1.setLastName("Smith");
            c1.setAddress("123 Main St");
            c1.setPostal_code("62701");
            c1.setPhone("555-111-2222");
            customerRepository.save(c1);

            Customer c2 = new Customer();
            c2.setFirstName("Jane");
            c2.setLastName("Doe");
            c2.setAddress("456 Oak Ave");
            c2.setPostal_code("97201");
            c2.setPhone("555-333-4444");
            customerRepository.save(c2);

            Customer c3 = new Customer();
            c3.setFirstName("Robert");
            c3.setLastName("Johnson");
            c3.setAddress("789 Pine Rd");
            c3.setPostal_code("73301");
            c3.setPhone("555-555-6666");
            customerRepository.save(c3);

            Customer c4 = new Customer();
            c4.setFirstName("Emily");
            c4.setLastName("Davis");
            c4.setAddress("321 Elm St");
            c4.setPostal_code("80201");
            c4.setPhone("555-777-8888");
            customerRepository.save(c4);

            Customer c5 = new Customer();
            c5.setFirstName("Michael");
            c5.setLastName("Brown");
            c5.setAddress("654 Maple Dr");
            c5.setPostal_code("85001");
            c5.setPhone("555-999-0000");
            customerRepository.save(c5);
        }
    }
}
