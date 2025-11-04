package org.example.demo;

import java.util.*;

public class SetDemoAgain {

    public static void main(String[] args) {
         Set<Run> set=new HashSet<>(); // unorderd
//        Set<String> set=new TreeSet<>();

        set.add(new Run(1));
        set.add(new  Run(46));
        set.add(new  Run(6));
        set.add(new  Run(16));
        set.add(new  Run(16));
        set.add(new  Run(36));

        System.out.println(set);
        System.out.println(set.contains(new  Run(36)));
    }
}

class Run{
    int runs ;

    public Run(int runs) {
        this.runs = runs;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }


    @Override
    public String toString() {
        return "Run{" +
                "runs=" + runs +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Run run = (Run) o;
        return runs == run.runs;
    }

    @Override
    public int hashCode() {
        // return Object.hashCode(runs);
        return UUID.randomUUID().hashCode();
    }
}