package com.epam.rd.qa.inheritance;

import java.math.BigDecimal;

public class SalesPerson extends Employee {
    private int percent;

    public SalesPerson(String name, BigDecimal salary, int percent) {
        super(name, salary);
        if (percent <= 0) {
            throw new UnsupportedOperationException("percenet must be greater than 0 ");
        }
        this.percent = percent;
    }

    @Override
    public void setBonus(BigDecimal bonus) {
        //BigDecimal two = new BigDecimal(2);
        if (bonus.compareTo(BigDecimal.ZERO) <= 0) {
            throw new UnsupportedOperationException("bonus must be greater than 0 ");
        }
        if (percent > 100 && percent <= 200) {
            super.setBonus(bonus.multiply(new BigDecimal(2)));
        } else {
            if (percent > 200) {
                super.setBonus(bonus.multiply(new BigDecimal(3)));
            } else {
                super.setBonus(bonus);
            }
        }

    }
}
