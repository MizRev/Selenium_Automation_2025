package Day2_100725;

import java.util.ArrayList;

public class T3_String_ArrayList {
    public static void main(String[] args) {
            //Create countries ArrayList
            ArrayList <String> countries = new ArrayList<>();
        countries.add("USA");
        countries.add("China");
        countries.add("Bangladesh");
        countries.add("Canada");

        //print out the first and third value from countries list
        System.out.println("First value is " + countries.get(0) + " and the third value is " + countries.get(2));

        countries.add("Mexico");
        System.out.println("My new value is " + countries.get(4));


    }//end of main

}//end of class
