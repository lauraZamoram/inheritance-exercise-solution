package com.epam.rd.qa.inheritance;

import java.math.BigDecimal;

public class Company {
    private Employee[] employees;

    public Company(Employee[] employees) {
        if(employees == null || employees.length ==0 ){
            throw new UnsupportedOperationException("ypu must add at least 1 employee");
        }
        this.employees = employees;
    }

    public void giveEverybodyBonus(BigDecimal companyBonus) {
        if (companyBonus.compareTo(BigDecimal.ZERO) <= 0){
            throw new UnsupportedOperationException("bonus must be greater than 0 ");
        }
        for (Employee employee : employees) {
            employee.setBonus(companyBonus);
        }
    }

    public BigDecimal totalToPay() {
        //throw new UnsupportedOperationException();
        BigDecimal totalToPay = new BigDecimal("0");
        for (Employee employee : employees) {
            totalToPay = totalToPay.add(employee.toPay());
        }
        return totalToPay;
    }

    public String nameMaxSalary() {
        //throw new UnsupportedOperationException();
        Employee maxSalary = employees[0];
        for (Employee employee : employees) {
            if(employee.toPay().compareTo(maxSalary.toPay()) >0  ){
                maxSalary = employee;
            }
        }
        return maxSalary.getName();
    }


    /*
     public Employee[] getEmployees (){
        return employees;
     }
     */
}
