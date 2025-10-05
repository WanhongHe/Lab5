//import Scanner
import java.util.Scanner;

/**
 * Program Description
 * 1) This program checks if a number is prime or not.
 * 2) It asks the user for a number greater than 2.
 * 3) It repeats if the user wants to test another number.
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 2025-10-04
 */

public class Prime { //Remove _Starter.
    public static void main (String[] args){
        //vars section
        Scanner keyboard = new Scanner(System.in); //create Scanner object
        int number; //int var for number entered by user
        boolean isPrime; //boolean var for result from testForPrime()
        String playAgain; //String var for do-while loop

        do{ //do-while loop, loop again if user says yes
            System.out.print("Enter a whole number >2 (ie 19) to test if prime: "); //Prompt for number
            number = keyboard.nextInt(); //get number from user

            isPrime = testForPrime(number); //set isPrime to result of testForPrime()

            if (isPrime) //if true display prime
                System.out.println(number + " is prime");
            else //otherwise not prime
                System.out.println(number + " is not prime");

            System.out.print("\nEnter yes to test another number, no to quit: "); //prompt to play again
            playAgain = keyboard.next(); //get user answer
            System.out.println(); //blank line
        } while (playAgain.equalsIgnoreCase("yes")); //loop again if yes
    } //end main

    /**
     * Tests if a number is prime.
     * @param inNumber number to test
     * @return true if prime, false otherwise
     */
    private static boolean testForPrime(int inNumber){ //write header here
        int inNumberSqRt = (int)Math.sqrt(inNumber); //int for square root of number
        boolean isPrimeMeth = true; //boolean var for prime test

        for (int i = 2; isPrimeMeth && i <= inNumberSqRt; i++){ //loop to test factors up to square root
            if (inNumber % i == 0) //if divisible not prime
                isPrimeMeth = false; //set to false
        }

        return isPrimeMeth; //return ?
    } //end testForPrime
} //end class
