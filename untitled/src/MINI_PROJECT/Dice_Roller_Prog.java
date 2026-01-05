package MINI_PROJECT;
import java.util.Scanner;
import java.util.Random;
public class Dice_Roller_Prog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int NumOfDices;
        int total=0;
        System.out.println("----------Dice_Roller-----------");
        System.out.println("Enter the dices to be rolled: ");
        NumOfDices = sc.nextInt();
        if(NumOfDices > 0){
            for(int i=0;i<NumOfDices;i++){
                int roll = r.nextInt(1,7);
                rolled_dice(roll);
                System.out.println("You rolled: "+roll);
                total +=roll;
                System.out.println("TOTAL: "+total);
            }
        }
        else {
            System.out.println("NumOfDice can't be negative");
        }

        sc.close();
    }
    static void rolled_dice(int roll){
        String roll1 = " ┌──────────┐\n" +
                       " │          │\n" +
                       " │    ●     │\n" +
                       " │          │\n" +
                       " └──────────┘\n";
        String roll2 = " ┌──────────┐\n" +
                       " │ ●        │\n"+
                       " │          │\n"+
                       " │        ● │\n"+
                       " └──────────┘\n";
        String roll3 = " ┌──────────┐\n"+
                       " │ ●        │\n"+
                       " │     ●    │\n"+
                       " │        ● │\n"+
                       " └──────────┘\n";
        String roll4 = " ┌──────────┐\n"+
                       " │  ●     ● │\n"+
                       " │          │\n"+
                       " │  ●     ● │\n"+
                       " └──────────┘\n";
        String roll5 = " ┌──────────┐\n"+
                       " │ ●      ● │\n"+
                       " │     ●    │\n"+
                       " │ ●      ● │\n"+
                       " └──────────┘\n";
        String roll6 = " ┌──────────┐\n"+
                       " │ ●      ● │\n"+
                       " │ ●      ● │\n"+
                       " │ ●      ● │\n"+
                       " └──────────┘\n";

        switch(roll){
            case 1 -> System.out.print(roll1);
            case 2 -> System.out.print(roll2);
            case 3 -> System.out.print(roll3);
            case 4 -> System.out.print(roll4);
            case 5 -> System.out.print(roll5);
            case 6 -> System.out.print(roll6);
            default -> System.out.print("INVALID INPUT!!!");
        }

    }

}
