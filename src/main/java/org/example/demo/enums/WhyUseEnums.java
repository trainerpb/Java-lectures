package org.example.demo.enums;

/***
 * This class shows why we need some constants and
 * why won't only constants  suffice ?
 *
 */
public class WhyUseEnums {

    public static void main(String[] args) {
          WhyUseEnums.doSomeWorkWithEnums(DayOfWeek.SUN);

          /* Convert String to enum */
          String someInput="Robibar";
          DayOfWeek dayOfWeek= Enum.valueOf(DayOfWeek.class, someInput);

    }

    static final int SUN=0;
    /**
     * This method takes numberOfDay ( 0=SUNDAY, 1=MONDAY ... , 6= SAT)
     * @param numberOfWeek
     */
    static  void doSomeWork(int numberOfWeek){

        System.out.println("I work based on Day "+numberOfWeek);
    }

    /**
     * This method takes numberOfDay ( 0=SUNDAY, 1=MONDAY ... , 6= SAT)
     * @param dayOfWeek
     */
    static  void doSomeWorkWithEnums(DayOfWeek dayOfWeek){

        System.out.println("I work based on dayOfWeek [[enum]] "+dayOfWeek);
        System.out.println("My ordinal is : "+dayOfWeek.ordinal());
        System.out.println("values "+ dayOfWeek.name());
//        DayOfWeek aDayThatNeverComes =new DayOfWeek(8);   Cannot do this because of private constructor
        System.out.println(""+ dayOfWeek.getClass().getName());
        System.out.println(dayOfWeek.getClass().getSuperclass().getName());
    }

    enum DayOfWeek /*extends DummyClass*/{
        MON(10),SUN(5),TUES(59),WED(78),THU(45),FRI(100),SAT(78);
        int myValue;
        private DayOfWeek(int x){
            this.myValue=x;

        }

        @Override
        public String toString() {
            return this.name()+" "+this.myValue;
        }
    }


    /***
     * NOT allowed
     * */
//    class LetsSeeIfICanInheritEnum extends DayOfWeek{
//
//    }


   static class  DummyClass{

    }


}
