package com.example;

public class Amount  {

    private final Double _amount;
    private final char _symbol;

    public Amount(Double amount) {
        this._amount = amount;
        if(this._amount >= 0) {
            this._symbol = '+';
        }
        else {
            this._symbol = '-';
        }
    }

    public Double value() {
       return this._amount;
    }

    public String toString() {
        return this._symbol + Double.toString(Math.abs(this._amount));
    }
}
