//import Scanner
import java.util.Scanner;

/**
 * Program Description
 * 1) This program shows how far an object falls in a given time.
 * 2) It uses a method with a formula and displays the results in a table.
 * 3) The user enters the number of seconds to calculate.
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 2025-10-04
 */

public class FallingDistance { //Remove _Starter.
    public static final double ACCELERATION = 9.8;  //public constant for acceleration
    public static void main (String[] args){
        ////vars section
        Scanner keyboard = new Scanner(System.in); //create Scanner object
        double distance; //double var for distance
        int numOfSecs; //int var for numOfSecs

        System.out.print("Please enter how many seconds to compute: "); //Display Please enter how many seconds to compute:
        numOfSecs = keyboard.nextInt(); //get input from user for numOfSecs

        System.out.println(); //blank line
        System.out.println("Time(secs)\tDistance(m)"); //Display Time(secs) Distance(m)
        System.out.println("=========\t==========="); //Possibly add ========= under Time and Distance, see Lab5 output example

        for (int t = 1; t <= numOfSecs; t++){ //for loop that runs for each second
            distance = getDistance(t); //distance is assigned by getDistance() that passes current second from for loop
            System.out.printf("%d\t\t%.1f%n", t, distance); //Display current second and distance with nice formatting (2 dec places for distance).  printf will work well here
        }
    } //end main

    /**
     * Finds the distance an object falls after a given number of seconds.
     * @param seconds how many seconds it falls
     * @return distance in meters
     */
    private static double getDistance(int seconds){ ////Create getDistance header with correct return type and parameter.  Since main method is calling, must be static.  Can be public or private
        return 0.5 * ACCELERATION * Math.pow(seconds, 2); ////the body just needs to be a single statement, a return that calculates distance.  See Lab5 for the formula
    } //end getDistance
} //end class

