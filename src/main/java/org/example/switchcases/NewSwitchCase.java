package org.example.switchcases;

import java.time.DayOfWeek;

public class NewSwitchCase {


    public static void main(String[] args) {
        switchWithoutBreak(DayOfWeek.MONDAY);



    }

    static String switchWithoutBreakReturningValue(DayOfWeek d){
      return   switch (d){
                case SUNDAY->
                        "Hurrah! Holiday!!";

                case MONDAY->
                        "Hurrah! Fullday!!";

                case TUESDAY->
                        "Hurrah! 6 Class!!";

                case WEDNESDAY->
                        "Hurrah! KFC Day!!";

                case THURSDAY->
                   "Hurrah! LAKHIBAR!!";

            case FRIDAY->
                    "Hurrah! MOVIEDAY!!";

            case SATURDAY->
                    "Hurrah! MATCHDAY!!";

        };
    }



    static void switchWithoutBreak(DayOfWeek d){
        switch (d){
            case SUNDAY->
                System.out.println("Hurrah! Holiday!!");

            case MONDAY->
                System.out.println("Hurrah! Fullday!!");

            case TUESDAY->
                System.out.println("Hurrah! 6 Class!!");

            case WEDNESDAY->
                System.out.println("Hurrah! KFC Day!!");

            case THURSDAY->
                System.out.println("Hurrah! LAKHIBAR!!");

            case FRIDAY->
                System.out.println("Hurrah! MOVIEDAY!!");

            case SATURDAY->
                System.out.println("Hurrah! MATCHDAY!!");

        }
    }

    static void simpleSwitchDemo(DayOfWeek d){
        switch (d){
            case SUNDAY:
                System.out.println("Hurrah! Holiday!!");
                break;
            case MONDAY:
                System.out.println("Hurrah! Fullday!!");
                break;
            case TUESDAY:
                System.out.println("Hurrah! 6 Class!!");
                break;
            case WEDNESDAY:
                System.out.println("Hurrah! KFC Day!!");
                break;
            case THURSDAY:
                System.out.println("Hurrah! LAKHIBAR!!");
                break;
            case FRIDAY:
                System.out.println("Hurrah! MOVIEDAY!!");
                break;
            case SATURDAY:
                System.out.println("Hurrah! MATCHDAY!!");
                break;
        }


    }
}
