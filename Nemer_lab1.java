/*
* Name: Nemer_Lab1
* Write a Java program that will calculate ticket pricing for 3 customers based on their ages.
* Programmer: Sham Nemer
* Date: 9 / 8 / 2025
*/ 
// Import the Scanner class to get user input
import java.text.DecimalFormat;
import java.util.Scanner;
// Create the main class
public class Nemer_lab1 {
// Using Scanner to get the users input
   public static void main(String[] args) {
      Scanner userInput = new Scanner(System.in);
// Asking the user to enter the first customers last name and age and storing the values in declared variables
      System.out.print("Please enter last name of customer 1: ");
      String name;
      name = userInput.next();

      System.out.print("Please enter age of customer 1: ");
      int age; 
      age = userInput.nextInt();
      int ticketPrice = 0;  
// Moves to the next line after reading an integer
      userInput.nextLine();

// Using if else statements to determine the ticket price based on the age entered
      if (age <= 5 && age >= 0) {
         ticketPrice = 0;
      } else if (age >= 6 && age <= 12) {
         ticketPrice = 5;
      } else if (age >=13 && age <= 17) {
         ticketPrice = 8;
      } else if (age >=18 && age <= 59) {
         ticketPrice = 12;
      } else if (age > 60) {
         ticketPrice = 6;
      }
      else {
         System.out.println("Invalid age entered.");
      }

// Asking the user to enter the second customers last name and age and storing the values in declared variables
      System.out.print("Please enter last name of customer 2: ");
      String name1;
      name1 = userInput.next();

      System.out.print("Please enter age of customer 2: ");
      int age1;
      age1 = userInput.nextInt();
      int ticketPrice1 = 0;  
// Moves to the next line after reading an integer
      userInput.nextLine();

// Using if else statements to determine the ticket price based on the age entered
      if (age1 <= 5 && age1 >= 0) {
         ticketPrice1 = 0;
      } else if (age1 >= 6 && age1 <= 12) {
         ticketPrice1 = 5;
      } else if (age1 >=13 && age1 <= 17) {
         ticketPrice1 = 8;
      } else if (age1 >=18 && age1 <= 59) {
         ticketPrice1 = 12;
      } else if (age1 > 60) {
         ticketPrice1 = 6;
      }
      else {
         System.out.println("Invalid age entered.");
      }

// Asking the user to enter the third customers last name and age and storing the values in declared variables
      System.out.print("Please enter last name of customer 3: ");
      String name2;
      name2 = userInput.next();

      System.out.print("Please enter age of customer 3: ");
      int age2;
      age2 = userInput.nextInt();
      int ticketPrice2 = 0;  
// Moves to the next line after reading an integer
      userInput.nextLine();

// Using if else statements to determine the ticket price based on the age entered
      if (age2 <= 5 && age2 >= 0) {
         ticketPrice2 = 0;
      } else if (age2 >= 6 && age2 <= 12) {
         ticketPrice2 = 5;
      } else if (age2 >=13 && age2 <= 17) {
         ticketPrice2 = 8;
      } else if (age2 >=18 && age2 <= 59) {
         ticketPrice2 = 12;
      } else if (age2 > 60) {
         ticketPrice2 = 6;
      }
      else {
         System.out.println("Invalid age entered.");
      }
      System.out.println();

// Printing out the customers last names, ages, and ticket prices
      System.out.println("Customer 1 Name: " + name);
      System.out.println("Customer 1 Age: " + age); 
      System.out.println("Customer 1 Ticket Price: $" + ticketPrice);
// Adding a space between each customers information
      System.out.println();
      System.out.println("Customer 2 Name: " + name1);
      System.out.println("Customer 2 Age: " + age1); 
      System.out.println("Customer 2 Ticket Price: $" + ticketPrice1);

      System.out.println(); 
      System.out.println("Customer 3 Name: " + name2);
      System.out.println("Customer 3 Age: " + age2); 
      System.out.println("Customer 3 Ticket Price: $" + ticketPrice2);
// Creating a decimal format with 2 decimal places 
      DecimalFormat df = new DecimalFormat("#.##");   
// Calculating and printing out the subtotal and total charge with the 5% tax         
      System.out.println();
      System.out.println("-----------------Calculations-----------------");
      double subTotal = ticketPrice + ticketPrice1 + ticketPrice2;
      System.out.println("Subtotal: $" + subTotal);
      double totalCharge = subTotal * 1.05;
      totalCharge = Double.valueOf(df.format(totalCharge)); // using the decimal format to format the total charge
      System.out.println("Total Charge: $" + totalCharge);
     }

}

