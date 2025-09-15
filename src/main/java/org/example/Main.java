package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        int age = 0;

        do {
            System.out.println("How old are you?");
            age = myScanner.nextInt();
            if(age < 0){
                System.out.println("Please try again and enter a number greater than -1");
            }
        }while (age < 0);

            int ageTillOneHundred = 100 - age;
            System.out.println("You only have " + ageTillOneHundred + " years until you are 100 years old!");

    }
}