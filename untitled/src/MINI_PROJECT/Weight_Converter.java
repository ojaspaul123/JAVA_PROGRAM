package MINI_PROJECT;

import java.util.Scanner;
public class Weight_Converter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        double weight,newweight;
        System.out.println("1.CONVERT GRAMS TO KILOGRAMS");
        System.out.println("2.CONVERT KILOGRAMS TO GRAMS");
        System.out.println("Enter your choice :");
        choice = sc.nextInt();
        if(choice==1){
            System.out.println("Enter your weight in Grams: ");
            weight = sc.nextDouble();
            newweight = weight / 1000 ;
            System.out.println(weight+" Grams = "+newweight+" KiloGrams.");
        }
        else if(choice==2){
            System.out.println("Enter your weight in KiloGrams: ");
            weight = sc.nextDouble();
            newweight = weight * 1000 ;
            System.out.println(weight+"KiloGrams = "+newweight+" Grams.");
        }
        else {
            System.out.println("INVALID USER-INPUT!!!    ");
        }

        sc.close();

    }
}
