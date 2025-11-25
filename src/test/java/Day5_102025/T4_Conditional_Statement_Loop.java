package Day5_102025;

public class T4_Conditional_Statement_Loop {
    public static void main(String[] args) {

        //create a linear array of fruits
        String[] fruits = new String[]{"Grape","Orange","Banana","Apple"};

        //loop through entire linear array but print only when the fruit is grape or apple
        for (int i = 0; i < fruits.length; i++){

            if (fruits[i] == "Grapes"){
                System.out.println("The fruit is " + fruits[i]);
            }//end of if
            else if (fruits[i] == "Apple"){
                System.out.println("The fruit is " + fruits[i]);
            }//end of else if

        } //end of loop
    }//end of main
}//end of class
