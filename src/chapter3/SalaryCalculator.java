package chapter3;


/*
If statement.
All salespeople get a payment of $1000 a week.
Sales people who exceed 10 sales get an additional bonus of $250.
 */

import java.util.Scanner;

public class SalaryCalculator {
    public static void main(String[] args){

        // initialize(declaring variables and assigning values) known values
        int salary = 1000;
        int bonus = 250;
        int quota = 10;

        // Get values for the unknown (lets ask them)
        System.out.println("How many sales did the employee make this week?");
        Scanner scanner = new Scanner(System.in);
        int sales = scanner.nextInt();
        scanner.close();

        //Quick detour for the bonus earners
        if(sales > quota){
            salary = salary + bonus; // note data type int already declared above
        }

        // Output
        System.out.println("The employee's pay is $" + salary);
    }
}

