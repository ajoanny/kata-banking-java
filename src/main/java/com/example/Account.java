package com.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Account {
    private final ArrayList<Transaction> transactions;

    public Account(){
        this.transactions = new ArrayList<Transaction>();
    }

    public void deposit(LocalDate date, Double amount) {
        this.transactions.add(new Transaction(date, amount));
    }

    public void withdraw(LocalDate date, Double amount) {
        this.transactions.add(new Transaction(date, -1 * amount));
    }

    public List<String[]> statements() {
        List<String[]> result = new ArrayList<>();
        Double balance = 0.0;
       for(Transaction t: this.transactions) {
           String[] formattedTransaction = t.format();
           balance += t.amount();

           String[] data = {formattedTransaction[0], formattedTransaction[1], balance.toString()};
           result.add(data);
        }

        return result;
    }
}
