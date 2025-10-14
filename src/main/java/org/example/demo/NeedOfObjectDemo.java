package org.example.demo;

import org.example.model.Address;

public class NeedOfObjectDemo {

    // write a method that accepts anything: primitives, array of primitives, objects or array of object
    // of any class

    static void methodForInt(int i){
        // do something
    }
    static void methodForIntArray(int[] i){
        // do something
    }
    static void methodForString(String i){
        // do something
    }

    static void methodForStringArray(String[] i){
        // do something
    }

    static void methodForAddress(Address i){
        // do something
    }

    static void methodForAddressArray(Address[] i){
        // do something
    }

    static void methodForAll(Object i){
        System.out.println(i);
    }

    public static void main(String[] args) {
        methodForAll(5);
        methodForAll(new int[]{5,78,90});
        methodForAll(new int[][]{{2,3},{567,89}});
        methodForAll("Shubhadeep Roy");
        methodForAll(new String[]{"Shubhadeep Roy","Abhraneel"});
        methodForAll(new Address());
        methodForAll(new Address[4]);
    }

}
