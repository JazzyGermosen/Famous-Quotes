package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    // creating a scanner to prompt for user info
    public static Scanner sayings = new Scanner(System.in);

    static void main(String[] args) {
        // creating an array of quotes
        String[] quotes = { "Let them go", "When things don't go right, go left", "patience is power", "Love is love", "Don't give up", "have no fear", "Try your best", "Find your path", "Reach for the sky" };
        int numOfQuote = 10;

        // forgot to make the user pick a number between 1 and 10
        System.out.println(" pick a number between 1 and 10 for a quote!");

        // prompting the user to input a number
        int response = sayings.nextInt();
        System.out.println(quotes[response - 1]);

        //creating a method that will also print the
        //creating a for loop statement for the quotes
        // i know i want to create a method but i again cannot call on variables from another method :sob:
        //there was no need for a loop :sob:
        // now that we have working code, test with a number that doesnt exist




    }
}
