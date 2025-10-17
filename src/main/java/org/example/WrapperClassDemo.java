package org.example;

/***
 * Wrapper class - Eg. Integer
 *  1. Immutable
 *  2. Constant Pool up to a limit
 *  3. Use Integer class to:
 *      a) Convert String to int
 *      b) convert String to int of a given radix using overloaded parseInt
 *  4. Auto-boxing and Auto-unboxing - VERY, VERY IMPORTANT
 *
 *
 *
 */
public class WrapperClassDemo {
    public static void main(String[] args) {
//        basics();
//        constantPool();

        Integer x = 64;
//        x.;
    }

    private static void constantPool() {
        Integer y = 127;
        Integer x = 127;
        // integer pool has a maximum value limit up to 127.
        System.out.println(x==y);
        System.out.println(x.equals(y));
    }

    private static void basics() {
        int x=6;
        Integer y=x;
        x=y;

        String w="ff";
        x=Integer.parseInt(w, 16);
        System.out.println(x);
    }
}
