package ActionItem;

import java.util.ArrayList;

public class Automation_ArrayList_Region_AreaCode_Ai01 {

    public static void main(String[] args) {
        //Create regions ArrayList
        ArrayList <String> regions = new ArrayList<>();
        regions.add("North East");
        regions.add("South East");
        regions.add("South West");

        //Print out the first and last value from regions list
        System.out.println("The first region is " + regions.get(0)+ " and the last region is " + regions.get(2));

        //Create areaCode Arraylist
        ArrayList <Integer> areaCode = new ArrayList<>();
        areaCode.add(305);
        areaCode.add(954);
        areaCode.add(754);

        //Print the second and third value from areaCode list
        System.out.println("The second areaCode is " + areaCode.get(1) + " and the third areaCode is " + areaCode.get(2));

        //Print our size of region list
        System.out.println("The size of the regions list is " + regions.size());

    }//end of main
}//end of class
