package org.sid.ebankingbackend.repositories;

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



//@DataJpaTest 
public class BankAccountRepositoryTest {

    @Autowired 
    BankAccountRepository bankAccountRepository;

    @BeforeEach 
    public void setUpBankAccounts(){


        Long customerId = 34L;

        Customer customer1 = new Customer(customerId, null, null, null);

        BankAccount bankAccount1 = BankAccount.builder()
                                        .id("123")
                                        .Balance(123L)
                                        .createdAt(null)
                                        .accountOperations(null)
                                        .customer(null)
                                        .status(AccountStatus.CREATED)
                                        .build();

        bankAccountRepository.save(bankAccount1);
        
    }


    //@Test
    void testFindByCustomerIdWhenNoAccountAssociated() {

        String customerId = "34L";

        List<BankAccount> result = bankAccountRepository.findByCustomerId(customerId);

        


    }
}
