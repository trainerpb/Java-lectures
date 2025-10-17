package org.example;

/***
 * *******************
 *  1. String is an immutable class
 *  2. String constant pool
 *      a. Helps manage memory
 *      b. same reference bcoz immutable
*   3. new String(arg) helps create a new object and disregards
 *      String constant pool
 *
 *
 *
 * ********************
 */
public class StringEqualityCheck {

    public static void main(String[] args) {

        String x="Shoaib";
        String y="Shoaib";
        String z=new String ("Shoaib");
        // check reference equality
        System.out.println(x==y);
        // chk value equality
        System.out.println(x.equals(y));
// check reference equality
        System.out.println(x==z);
        // chk value equality
        System.out.println(x.equals(z));
    }



}
