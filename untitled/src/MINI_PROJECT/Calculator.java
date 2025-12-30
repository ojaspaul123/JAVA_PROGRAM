package MINI_PROJECT;

import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double firstnum,secnum,result = 0;
        String operator;
        System.out.println("Enter first number: ");
        firstnum = sc.nextDouble();
        System.out.println("Enter Second number: ");
        secnum = sc.nextDouble();
        System.out.println("Enter your Operator(+,-,*,/,%,^): ");
        operator = sc.next();

        switch(operator){
            case "+" -> result = firstnum+secnum ;
            case "-" -> result = firstnum-secnum ;
            case "*"  -> result = firstnum*secnum ;
            case "/" -> {
                if(secnum==0){
                    System.out.println("cant divide by zero!!!!");
                }else{result = firstnum/secnum ;}
            }
            case "%" -> result = firstnum%secnum ;
            case "^" -> result = Math.pow(firstnum,secnum);
        }
        System.out.println("Result: "+result);


        sc.close();
    }
}
