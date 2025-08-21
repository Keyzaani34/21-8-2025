public class AccountTest {
        AccountTest sa0001 = new AccountTest();
        sa0001.balance = 1000;
        sa0001.name = "Damien";
        sa0001.interestRate = 0.02;

        AccountTest sa0002 = new AccountTest();
        sa0002.balance = 2000;
        sa0002.name = "Bill";
        sa0002.interestRate = 0.03;

        // TANPA INI tidak akan ada output
        sa0001.displayAccount();
        sa0002.displayAccount();
    }
}