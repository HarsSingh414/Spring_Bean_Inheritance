package org.example;

import java.sql.Struct;

public class Employee {


    private String country;
    private int pin;
    private String policy;
    private int eid;
    private String employeeName;


    // Getter and Setter for country
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Getter and Setter for pin
    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    // Getter and Setter for policy
    public String getPolicy() {
        return policy;
    }

    public void setPolicy(String policy) {
        this.policy = policy;
    }

    // Getter and Setter for eid
    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    // Getter and Setter for employeeName
    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

@Override
    public String toString() {
        return "Employee{" +
                "country='" + country + '\'' +
                ", pin=" + pin +
                ", policy='" + policy + '\'' +
                ", eid=" + eid +
                ", employeeName='" + employeeName + '\'' +
                '}';
    }
}




