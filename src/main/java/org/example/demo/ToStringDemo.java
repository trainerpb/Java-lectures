package org.example.demo;

import org.example.model.Address;

import java.util.Arrays;

/***
 * This class is to show toString() method
 * String representation of an object
 */
public class ToStringDemo {
    public static void main(String[] args) {
        Address a1=new Address();
        a1.setCity("Kalyani");
        a1.setPin("741235");
        a1.setFirstLine("AB , XYZ Street Block A");
        System.out.println("a1 = "+a1+" its hasCode ="+Integer.toHexString(a1.hashCode()));

        Address[] addresses={a1};
        System.out.println("Address array : "+addresses);
        System.out.println(Arrays.toString(addresses));
    }
}
