package com.epam.rd.qa.inheritance;

import java.math.BigDecimal;

public class Manager extends Employee {
    private int clientAmount; // >=0 TAMBIEN

    public Manager(String name, BigDecimal salary, int clientAmount) {
        super(name, salary);
        if (clientAmount <= 0) {
            throw new IllegalArgumentException();
        }
        this.clientAmount = clientAmount;
    }

    @Override
    public void setBonus(BigDecimal bonus) {
        if (bonus.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException();
        }
        if (clientAmount > 100 && clientAmount <= 150) {
            super.setBonus(bonus.add(new BigDecimal("500")));
        } else {
            if (clientAmount > 150) {
                super.setBonus(bonus.add(new BigDecimal("1000")));
                } else {
                super.setBonus(bonus);
            }
        }
    }
}
