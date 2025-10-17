package org.example.model;



@lombok.Data
public class LombokedStudent {
    String name;
    String id;
    int marks;
    AddressV2 addressV2;

    public static void main(String[] args) {
       LombokedStudent s= new LombokedStudent();
        System.out.println(s);

        StudentRecord studentRecord=new StudentRecord("AB","12",100,new AddressV2());

    }
}
