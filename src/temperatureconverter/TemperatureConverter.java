/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package temperatureconverter;

 import java.util.ArrayList;
 import java.util.Scanner;
public class TemperatureConverter {

   
       




    public static void main(String[] args) {



        Scanner input = new Scanner(System.in);

        ArrayList<String> history = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     TEMPERATURE CONVERTER");
        System.out.println("================================");

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");

        System.out.print("Choose an option: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid choice!");
            input.close();
            return;
        }

        int choice = input.nextInt();

        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice!");
            input.close();
            return;
        }

        System.out.print("Enter temperature: ");

        if (!input.hasNextDouble()) {
            System.out.println("Invalid temperature!");
            input.close();
            return;
        }

        double temperature = input.nextDouble();
        double result;

        if (choice == 1) {

            result = (temperature * 9 / 5) + 32;

            history.add(temperature + " Celsius = "
                    + result + " Fahrenheit");

            System.out.println("Result: " + result + " Fahrenheit");

        } else if (choice == 2) {

            result = (temperature - 32) * 5 / 9;

            history.add(temperature + " Fahrenheit = "
                    + result + " Celsius");

            System.out.println("Result: " + result + " Celsius");

        } else if ( choice == 3){
            double result = temperature + 273.15;
            System.out.println("Result: " + result + " Kelvin");
        
        }
        else {

            System.out.println("Kelvin conversion will be added after merging.");
            input.close();
            return;
        }

        System.out.println("\nConversion History:");

        for (String item : history) {
            System.out.println(item);
        }

        input.close();
    }
}


    
    

