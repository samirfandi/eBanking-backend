package org.sid.ebankingbackend.repositories;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sid.ebankingbackend.entities.BankAccount;
import org.sid.ebankingbackend.entities.Customer;
import org.sid.ebankingbackend.enums.AccountStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;


@ActiveProfiles ("test")
@DataJpaTest 
public class BankAccountRepositoryTest {

    @Autowired 
    BankAccountRepository bankAccountRepository;

    Long customerId = 123L;
    Customer customer1 = new Customer(customerId, null, null, null);



    @BeforeEach 
    public void setUpBankAccounts(){

    

        BankAccount bankAccount1 = BankAccount.builder()
                                        .id(null)
                                        .Balance(123L)
                                        .createdAt(null)
                                        .accountOperations(null)
                                        .customer(customer1)
                                        .status(AccountStatus.CREATED)
                                        .build();

        bankAccountRepository.save(bankAccount1);
        
    }


    @Test
    public void testFindByCustomerIdWhenNoAccountAssociated() {

        List<BankAccount> result = bankAccountRepository.findByCustomerId(22L);

        assertTrue(result.size() == 0);

    }

     @Test
    public void testFindByCustomerIdWhenAccountAssociated() {


        List<BankAccount> result = bankAccountRepository.findByCustomerId(customerId);

        assertTrue(result.size() == 1);


    }
}
