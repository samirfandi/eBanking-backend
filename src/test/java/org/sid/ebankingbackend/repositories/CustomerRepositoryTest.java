package org.sid.ebankingbackend.repositories;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sid.ebankingbackend.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;


@ActiveProfiles ("test")
@DataJpaTest 
public class CustomerRepositoryTest {

    @Autowired 
    CustomerRepository customerRepository;

    public Customer customer1;
    public Customer customer2;


    @BeforeEach 
    public void setUpCustomers(){

        customer1 = new Customer(null, "test1","test1@gmail.com",null);
        customer2 = new Customer(null, "test2","test2@gmail.com",null);
        
    }

    @Test
    void testFindByNameContainsWhenNoCustomerSaved() {

        List<Customer> result = customerRepository.findByNameContains("berlin");
        assertTrue(result.isEmpty());

    }

    @Test
    void testFindByNameContainsWhenCustomerSavedAndWithValidKeyword() {
        
        customerRepository.save(customer1);
        List<Customer> result = customerRepository.findByNameContains("test1");
        assertTrue(result.size() == 1);

    }

    @Test 
    void testFindByNameContainsWhenCustomersSavedAndWithValidKeyword() {
        
        customerRepository.save(customer1);
        customerRepository.save(customer2);
        List<Customer> result = customerRepository.findByNameContains("test");
        assertTrue(result.size() == 2);

    }
}
