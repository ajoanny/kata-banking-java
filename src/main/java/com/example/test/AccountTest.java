package com.example.test;
import com.example.Account;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
    @Test
    void StatementsWhenNoDepositOrWithDraw() {
        Account account = new Account();
        assertEquals(new ArrayList<String[]>(), account.statements());
    }

    @Test
    void testStatementsWhenOneDeposit() {
        Account account = new Account();

        account.deposit(LocalDate.of(2026,1,1), 100.0);
        List<String[]> list = new ArrayList<>();
        String[] statement = {"2026/01/01","+100.0", "100.0"};
        list.add(statement);

        assertThat(account.statements())
                .usingRecursiveComparison()
                .isEqualTo(list);
    }

    @Test
    void testStatementsWhenMultipleDeposit() {
        Account account = new Account();

        account.deposit(LocalDate.of(2026,1,1), 100.0);
        account.deposit(LocalDate.of(2026,1,2), 150.0);
        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"2026/01/01","+100.0", "100.0"});
        list.add(new String[]{"2026/01/02","+150.0", "250.0"});

        assertThat(account.statements())
                .usingRecursiveComparison()
                .isEqualTo(list);
    }

    @Test
    void testStatementsWhenOneWithdraw() {
        Account account = new Account();

        account.withdraw(LocalDate.of(2026,1,1), 120.0);

        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"2026/01/01", "-120.0", "-120.0"});

        assertThat(account.statements())
                .usingRecursiveComparison()
                .isEqualTo(list);
    }

    @Test
    void testStatementsWhenMultipleWithdraw() {
        Account account = new Account();

        account.withdraw(LocalDate.of(2026,1,1), 120.0);
        account.withdraw(LocalDate.of(2026,1,2), 10.0);

        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"2026/01/01", "-120.0", "-120.0"});
        list.add(new String[]{"2026/01/02", "-10.0", "-130.0"});

        assertThat(account.statements())
                .usingRecursiveComparison()
                .isEqualTo(list);
    }

    @Test
    void testStatementsWhenMultipleTransactions() {
        Account account = new Account();

        account.withdraw(LocalDate.of(2026,1,1), 120.0);
        account.withdraw(LocalDate.of(2026,1,2), 10.0);
        account.deposit(LocalDate.of(2026,1,2), 230.0);

        List<String[]> list = new ArrayList<>();
        list.add(new String[]{"2026/01/01", "-120.0", "-120.0"});
        list.add(new String[]{"2026/01/02", "-10.0", "-130.0"});
        list.add(new String[]{"2026/01/02", "+230.0", "100.0"});

        assertThat(account.statements())
                .usingRecursiveComparison()
                .isEqualTo(list);
    }
}
