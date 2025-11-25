package Day3_101325;

import java.util.ArrayList;

public class T2_Loop_while {
    public static void main(String[] args) {

       //call Linear Array of countries
        String[] countries = new String[]{"Usa","Canada","Bangladesh","China","India"};

        //loop through entire linear array and print out each value using while
        int i = 0;
        while (i < countries.length){
            System.out.println("Country is " + countries[i++]);

        }//end of loop
    }//end of main
}//end of class
