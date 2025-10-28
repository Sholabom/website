package chapter2;

import java.util.Scanner;

public class assingment_coffee {
    public static void main(String[] args) {
        // asking the user for the season of the year
        System.out.println("please enter the season of the year");
        Scanner scanner = new Scanner(System.in);
        String season = scanner.next();

        // asking the user to pick a number
        System.out.println("please enter a whole number?");
        int number = scanner.nextInt();

        // asking the user for an adjective
        System.out.println("please enter adjective");
        String adjective = scanner.next();

        scanner.close();

        System.out.println("On a " + adjective + " " + season + " day, i drink a minimum of " + number + "cups of coffee.");

    }
}
