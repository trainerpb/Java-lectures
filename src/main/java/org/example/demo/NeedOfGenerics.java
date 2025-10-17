package org.example.demo;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 * Not just equals(Object obj) but this is crucial
 * We shall discuss with Hashed Data Structures
 * such as HashSet, HashMap etc.
 */
public class NeedOfGenerics {

    public static void main(String[] args) {
//        demoClassCastException();
//        rightApproachWithInstanceOf();
        ArrayList<Integer> list=new ArrayList<>();

        list.add(5);
        list.add(7);
        list.add(9);
//        list.add("11");
        list.add(11);
        list.add(12);
//        list.add(new Date());

        for (var e: list) {
            System.out.println(e);

            if (!(e instanceof Integer)) {
                System.out.println("Not a Integer");
                continue;
            }

            if ( (Integer)e %6==0){
                System.out.println("We got it!");
            }
        }


    }

    private static void rightApproachWithInstanceOf() {
        Object inputObject=new Scanner(System.in).nextInt();
        if(inputObject instanceof Integer) {
            Integer wrongInteger = (Integer) inputObject;
            System.out.println("Value is " + wrongInteger);
        }else{
            System.out.println("Not an integer");
        }

    }

    private static void demoClassCastException() {
           Object inputObject="789";
           Integer wrongInteger=(Integer)inputObject;
        System.out.println("Value is "+wrongInteger);

    }
}
