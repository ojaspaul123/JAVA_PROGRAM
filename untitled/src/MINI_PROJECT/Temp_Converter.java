package MINI_PROJECT;

import java.util.Scanner;
public class Temp_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double temp,newtemp;
        String convert;
        System.out.println("Enter the temperature: ");
        temp = sc.nextDouble();
        System.out.println("Convert to Celcius OR Faherenheit?(C or F): ");
        convert = sc.next().toUpperCase();
        newtemp = (convert.equals("C"))? ((temp - 32) * 5 / 9) : (temp * 9 / 5) + 32;

        System.out.println(newtemp);
        sc.close();
    }
}
