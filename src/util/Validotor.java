package util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Validotor {

    private static final int MAX_ATTEMPT = 3;

    private static final String exit = "( press 0 to exit )";

     public static int  getValidChoice(Scanner sc ){

        int attempt = 0;
        int validInt ;

        while(attempt < MAX_ATTEMPT){

            try{
                System.out.println("Enter the Choice : ");
                validInt = sc.nextInt();
                sc.nextLine();

                if(validInt == 0){
                    break;
                }
                else{
                    return validInt;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Give only in Integers...");
                sc.nextLine();
            }

            attempt++;

        }

        if(isMaxAttempt(attempt)){
            System.out.println("Max Attempt...");
        }
        
        return -1;


    }



    public static int  getValidInt(Scanner sc , String fieldName){

        int attempt = 0;
        int validInt ;

        while(attempt < MAX_ATTEMPT){

            try{
                displayEnter(fieldName);
                validInt = sc.nextInt();
                sc.nextLine();

                if(validInt == 0){
                    break;
                }
                else{
                    return validInt;
                }
            }
            catch(InputMismatchException e){
                System.out.println("Give only in Integers...");
                sc.nextLine();
            }

            attempt++;

        }

        if(isMaxAttempt(attempt)){
            System.out.println("Max Attempt...");
        }
        
        return -1;


    }

    public static String getValidInput(Scanner sc , String fieldName){

        int attempt = 0;
        String input;

        while(attempt < MAX_ATTEMPT){

            displayEnter(fieldName);
            input = sc.nextLine();

            if(input.equals("0")){
                break;
            }
            else if(input.isEmpty()){
                System.out.println("Empty Value doesnot allowed...");
                attempt++;
            }
            else{
                return input;
            }

        }

        
        if(isMaxAttempt(attempt)){
            System.out.println("Max Attempt...");
        }

        return null;
    }

    private static boolean isMaxAttempt(int attempt){

        return attempt > MAX_ATTEMPT;
    }

    private static void displayEnter(String fieldName){
            System.out.println("Enter the " + fieldName + " " + exit);
    }



    
}
