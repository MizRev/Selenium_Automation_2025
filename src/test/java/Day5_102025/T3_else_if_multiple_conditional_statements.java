package Day5_102025;

public class T3_else_if_multiple_conditional_statements {
    public static void main(String[] args) {

        //declare three integer variables
        int a = 20;
        int b = 10;
        int c = 15;

        //using multiple conditions verify when a+b is greater than c, less than c, or equal to c
        if (a + b > c){
            System.out.println("a + b is greater than c");
        } else if (a + b < c) {
            System.out.println("a + b is less than c");
        } else {
            System.out.println("a + b is equal to c");
        }


    }//end of main
}//end of class
