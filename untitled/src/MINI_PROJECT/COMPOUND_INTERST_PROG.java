package MINI_PROJECT;

import java.util.Scanner;
public class COMPOUND_INTERST_PROG {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double Principle,rate,amount;
        int timecompound,years;

        System.out.println("Enter the principle amount: ");
        Principle=scanner.nextDouble();
        System.out.println("Enter the interest rate(in %) : ");
        rate = scanner.nextDouble()/100;
        System.out.println("Enter the n of times compound per year: ");
        timecompound=scanner.nextInt();
        System.out.println("enter the n of years: ");
        years=scanner.nextInt();

        amount = Principle * Math.pow((1+rate/timecompound),timecompound*years);
        System.out.printf("the total amount after %d years is $%.2f",years,amount);

        scanner.close();
    }

}
