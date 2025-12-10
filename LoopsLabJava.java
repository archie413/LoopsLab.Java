/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loopslab.java;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class LoopsLabJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

do {
    System.out.println("");
    System.out.println("1: CALCULATOR FOR MULTIPLICATION (1-10)");
    System.out.println("2: ADDITION FACTORIAL (1-X)");
    System.out.println("3: CALCULATOR FOR FACTORIAL");
    System.out.println("4: ODD AND EVEN NUMBERS (1-X)");
    System.out.println("5: REVERSE NUMBERS");
    System.out.println("6. EXIT");
    System.out.println("\nCHOOSE A PROGRAM: ");
    choice = input.nextInt();

switch (choice) {
        case 1: {
        System.out.println("\nPlease enter an Integer.\n");
        int a = input.nextInt();
        for (int i = 1; i <= 10; i++) {
        System.out.printf("%d x %d = %d \n", a, i, a * i);
        }
        break;
        }
        
        case 2: { 
        System.out.print("Enter a number: ");
        int b = input.nextInt();
        int sum = 0;
        int i = 1; 
        
        while (i <= b) {
            sum += i;
            i++;
        }
        System.out.println("Sum = " + sum);      
        break;
        }
        
        case 3: {
        System.out.println("\nEnter a number: ");
        int c = input.nextInt();
        int factorial = 1;
        do {
        factorial *= c;
        c--;
        } while (c >= 1);
        System.out.println("Factorial = " + factorial);
        }
        break;
        
        case 4: {
        System.out.println("\nEnter a Number:");
        int d = input.nextInt();

        System.out.println("\nEven numbers: ");
        for (int i = 0; i <= d; i += 2) {
        System.out.println(i);
        }
        System.out.println("\nOdd numbers: ");
        for (int x = 1; x <= d; x += 2) {
        System.out.println(x);
        }
        break;
        }
        
        case 5: {
        System.out.println("\nEnter a Number:");
        int e = input.nextInt();     
        int reversedNumber = 0;
         
        while (e != 0) {          
        int digit = e % 10;

        reversedNumber = reversedNumber * 10 + digit;

        e /= 10;
        }
        System.out.println("Reversed: " + reversedNumber);}
        break;
        
        case 6: {
        System.out.println("\nGood Bye");
        System.exit(0);
        }
        default:
        System.out.println("\nInvalid Choice");
        }

} while (choice != 0);

input.close();
    }
}
    