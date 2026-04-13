package com.example;

import java.time.LocalDate;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Account account = new Account();

        account.deposit(LocalDate.of(2026, 1,1), 1000.0);
        account.deposit(LocalDate.of(2026,2,2), 200.0);
        account.deposit(LocalDate.of(2026,3,1), 100.0);
        List<String[]> statements = account.statements();

        for(String[] data : statements) {
            System.out.print(data[0]);
            System.out.print(" ");
            System.out.print(data[0]);
            System.out.print(" ");
            System.out.print(data[1]);
            System.out.print(" ");
            System.out.println(data[2]);
        }
    }
}
