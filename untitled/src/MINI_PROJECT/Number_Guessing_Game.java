package MINI_PROJECT;

import java.util.Scanner;
import java.util.Random;

public class Number_Guessing_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int guess=0;
        int attempts=0;
        int randomnumber=r.nextInt(1,11);

        System.out.println("-----------Number guessing Game----------");
        System.out.println("<--Enter a number between 1-10--> ");

        while(guess != randomnumber){
              System.out.println("Enter a guess: ");
              guess = sc.nextInt();
              attempts++;
              if(guess > randomnumber){
                  System.out.println("Too High!!!");
              }
              else if (guess < randomnumber){
                  System.out.println("Too Low!!!");
              }
              else{
                  System.out.printf("COREECT!.THE NUMBER IS %d \n",randomnumber);
                  System.out.printf("No. of attempts: %d\n",attempts);
              }
        }
         System.out.println("You won!!!");
        System.out.println("--------------FINISH-----------------");
        sc.close();
    }
}
