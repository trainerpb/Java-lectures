package org.example.demo;

import org.example.model.Address;
import org.example.model.AddressV2;

/***
 *  To create copy objects that are mutually safe
 *  To prevent "কান টানলে মাথা আসে"
 */
public class CloneDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        AddressV2 a1=new AddressV2();
        a1.setCity("Kalyani");
        a1.setPin("741235");
        a1.setFirstLine("AB , XYZ Street Block A");
        a1.setGps(new double[]{1,2});
        System.out.println(a1);

        Object a3=a1.clone();
        System.out.println("a3 "+a3);

        a1.getGps()[0]=88.5;
        a1.setCity("Munich");

        System.out.println("a3 ---> "+a3);



    }

    // shallow -> of little depth
    private static void simpleCloning() throws CloneNotSupportedException {
        Address a1=new Address();
        a1.setCity("Kalyani");
        a1.setPin("741235");
        a1.setFirstLine("AB , XYZ Street Block A");
        System.out.println(a1);

        Object a3=a1.clone();
        System.out.println(a3);

        a1.setPin("000000");
        System.out.println("a1 : "+a1);
        System.out.println("a3 : "+a3);
    }

    private static void needOfClone() {
        Address a1=new Address();
        a1.setCity("Kalyani");
        a1.setPin("741235");
        a1.setFirstLine("AB , XYZ Street Block A");
        System.out.println(a1);

        Address a3=a1;
        System.out.println(a3);

        a1.setFirstLine("77/2 Park Street");

        System.out.println(a1);


        System.out.println(a3);
    }
}
