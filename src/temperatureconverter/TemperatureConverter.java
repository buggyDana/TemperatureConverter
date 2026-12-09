/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package temperatureconverter;

 
 import java.util.Scanner;
public class TemperatureConverter {

   
       




    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     TEMPERATURE CONVERTER");
        System.out.println("================================");

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");

        System.out.print("Choose an option: ");
        int choice = input.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = input.nextDouble();

        if (choice == 1) {

            double result = (temperature * 9 / 5) + 32;

            System.out.println("Result: " + result + " Fahrenheit");

        } else if (choice == 2) {

            double result = (temperature - 32) * 5 / 9;

            System.out.println("Result: " + result + " Celsius");

        } else if ( choice == 3){
            double result = temperature + 273.15;
            System.out.println("Result: " + result + " Kelvin");
        
        }
        else {

            System.out.println("Invalid choice!");

        }

        input.close();
    }
}

    
    

