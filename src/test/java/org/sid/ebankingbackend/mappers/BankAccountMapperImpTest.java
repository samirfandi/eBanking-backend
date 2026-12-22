package org.sid.ebankingbackend.mappers;


import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.jupiter.api.Test;
import org.sid.ebankingbackend.dtos.CurrentAccountDTO;
import org.sid.ebankingbackend.entities.BankAccount;
import org.sid.ebankingbackend.entities.CurrentAccount;
import org.sid.ebankingbackend.entities.Customer;
import org.sid.ebankingbackend.enums.AccountStatus;
import org.springframework.test.context.ActiveProfiles;


@ActiveProfiles ("test")
public class BankAccountMapperImpTest {


    BankAccountMapperImp underTest = new BankAccountMapperImp();


    @Test
    void testFromCurrentAccountToDTO() {


        Customer customer = new Customer(1L, "Ahmed", "ahmed@gmail.com", null);

        CurrentAccount currentAccount = new CurrentAccount();
        currentAccount.setId("1");
        currentAccount.setBalance(35);
        currentAccount.setStatus(AccountStatus.CREATED);
        currentAccount.setCustomer(customer);
        currentAccount.setOverDraft(65);



        CurrentAccountDTO expected = new CurrentAccountDTO("1", 35, null, AccountStatus.CREATED, underTest.fromCustomer(customer), 65);
        expected.setType(currentAccount.getClass().getSimpleName());

        CurrentAccountDTO result = underTest.fromCurrentAccount(currentAccount);

        AssertionsForClassTypes.assertThat(expected).usingRecursiveComparison().isEqualTo(result);

    }

    
    
    

}
