package Practice;

public class Study_session_1 {
    public static void main(String[] args) {

        //store a message into a string variable
        String message = "Welcome back Arisha";

        //define split command and split by space
        String[] splitMessage = message.split(" ");

        //print only the name from the message
        System.out.println(splitMessage[2]);
    }//end of main
}//end of class
