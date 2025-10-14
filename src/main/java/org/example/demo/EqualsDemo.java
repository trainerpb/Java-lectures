package org.example.demo;

import org.example.model.Address;

/**
 * To illustrate equals vs ref equality
 */
public class EqualsDemo {
    public static void main(String[] args) {
        Address a1=new Address();
        a1.setCity("Kalyani");
        a1.setPin("741235");
        a1.setFirstLine("AB , XYZ Street Block A");

        Address a2 =new Address();
        a2.setCity("Gayeshpur");
        a2.setPin("741235");
        a2.setFirstLine("CD , PQR Street Block Q");

        System.out.println(a1==a2); //false
        System.out.println(a1.equals(a2)); //depends on business logic

        Address a3=a1;
        System.out.println(a3==a1); // always true
        System.out.println(a3.equals(a1));  // always true
    }
}
