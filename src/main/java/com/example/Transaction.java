package com.example;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Transaction {
    private final LocalDate date;
    private final Amount amount;

    public Transaction(LocalDate date, Double amount) {
        this.date = date;
        this.amount = new Amount(amount);
    }

    public Double amount() {
        return this.amount.value();
    }

    public String[] format() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/DD");
        String[] data = {formatter.format(this.date), this.amount.toString()};
        return data;
    }
}
