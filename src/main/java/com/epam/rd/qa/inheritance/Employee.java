package com.epam.rd.qa.inheritance;

import java.math.BigDecimal;

public class Employee {
    private String name;
    private BigDecimal salary;
    private BigDecimal bonus;


    public Employee(String name, BigDecimal salary) {
        // name not empty and salary greater than 0 
        if (name == null || salary.compareTo(BigDecimal.ZERO) <= 0){
            throw new UnsupportedOperationException("name shuld not be empty and salary must be greater than 0 ");
        }
        this.name = name;
        this.salary = salary;
    }

    public void setBonus(BigDecimal bonus) {
        // bonus greater than 0
        if (bonus.compareTo(BigDecimal.ZERO) <= 0){
            throw new UnsupportedOperationException("bonus must be greater than 0 ");
        }
        this.bonus = bonus;
    }

    public BigDecimal toPay() {
        // throw new UnsupportedOperationException();
       return salary.add(bonus);
    }


    public String getName() {
        return name;
    }

    public BigDecimal getSalary() {
        return salary;
    }
     /* 
    public BigDecimal getBonus(){
        return bonus;
    }*/
    


}
