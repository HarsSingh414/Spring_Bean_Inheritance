package org.example;

public class Client {
    private String country;
    private int pin;
    private String policy;
    private int cid;
    private String clientName;
 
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
    public int getcid() {
        return cid;
    }

    public void setcid(int cid) {
        this.cid = cid;
    }

    // Getter and Setter for employeeName
    public String gclenteName() {
        return clientName;
    }

    public void setclientName(String clientName) {
        this.clientName = clientName;
    }

    @Override
    public String toString() {
        return "Client{" +
                "country='" + country + '\'' +
                ", pin=" + pin +
                ", policy='" + policy + '\'' +
                ", cid=" + cid +
                ", clientName='" + clientName + '\'' +
                '}';
    }
}