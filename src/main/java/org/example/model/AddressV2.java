package org.example.model;

import java.util.Arrays;

/**
 *  This class represents an address having
 *  fields like city, flt No. , street etc.
 */
public class AddressV2 implements Cloneable {
    String city;
    String pin;
    String firstLine;

    double[] gps;// lat, lng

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
                "gps = "+ Arrays.toString(gps)+'\'' +
                '}';
    }


    public double[] getGps() {
        return gps;
    }

    public void setGps(double[] gps) {
        this.gps = gps;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;

        AddressV2 address = (AddressV2) obj;
        return this.pin.equals(address.pin);


    }

    @Override
    /**
     * Deep cloning for this class
     */
    public Object clone() throws CloneNotSupportedException {
        AddressV2 result=(AddressV2) super.clone();
        result.setGps(this.gps.clone());
        return result;
    }
}
