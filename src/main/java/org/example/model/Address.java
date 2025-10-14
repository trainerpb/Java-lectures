package org.example.model;

/**
 *  This class represents an address having
 *  fields like city, flt No. , street etc.
 */
public class Address implements Cloneable {
    String city;
    String pin;
    String firstLine;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getFirstLine() {
        return firstLine;
    }

    public void setFirstLine(String firstLine) {
        this.firstLine = firstLine;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", pin='" + pin + '\'' +
                ", firstLine='" + firstLine + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;

        Address address = (Address) obj;
        return this.pin.equals(address.pin);


    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
