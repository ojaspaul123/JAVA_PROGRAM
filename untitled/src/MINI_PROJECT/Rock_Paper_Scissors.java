package MINI_PROJECT;
import java.util.Scanner;
import java.util.Random;
public class Rock_Paper_Scissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        String playerchoice;
        String computerchoice;
        String playname = "yes";

        String[] choices = {"rock", "paper", "Scissors"};

      do{
          System.out.println("---------------------------------------------------");
          System.out.println("-----ROCK, PAPER, SCISSORS GAME-----");
          System.out.print("Enter your move(rock. paper, scissors): ");
        playerchoice = sc.next().toLowerCase();

        if (!playerchoice.equals("rock") && !playerchoice.equals("paper") && !playerchoice.equals("scissors")) {
            System.out.println("Invalid User-Input");
        }
        computerchoice = choices[r.nextInt(3)];
        System.out.println("ComputerJii: " + computerchoice);

        if (playerchoice.equals(computerchoice)) {
            System.out.println("It's a Tie!");
        } else if (playerchoice.equals("rock") && computerchoice.equals("Scissors") ||
                playerchoice.equals("Scissors") && computerchoice.equals("paper") ||
                playerchoice.equals("paper") && computerchoice.equals("rock")) {
            System.out.println("You Won!");
        } else {
            System.out.println("You Lose!");
        }
        System.out.print("Play Again (Yes/No): ");
        playname = sc.next().toLowerCase();
    }
      while(playname.equals("yes"));
System.out.println("THANKYOU!");
        sc.close();
    }
}
