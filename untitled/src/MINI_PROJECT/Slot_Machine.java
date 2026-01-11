package MINI_PROJECT;
import java.util.Scanner;
import java.util.Random;
public class Slot_Machine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
           int balance = 100;
           int payout;
           int bet =0;
           String[] row;
           String playagain;

           System.out.println("----------------------------");
           System.out.println("----WELCOME TO JAVA SLOTS----");
           System.out.println("----------------------------");
           System.out.println("Symbols: 🍒🍓🥭🍄‍🍉");
           System.out.println("----------------------------");

           while (balance > 0) {
               System.out.println("Current Balance: ₹" + balance);
               System.out.print("Enter your bet amount: ");
               bet = sc.nextInt();

               if (bet > balance){
                   System.out.println("INSUFFICIENT BALANCE!");
                   continue;
               }
               else if (bet <0 ){
                   System.out.println("Amount can't be Negative!");
               }
               else {
                   balance -= bet;
                   System.out.println("SHOW BALANCE: ₹"+ balance);
               }
               System.out.println("-----Spinning-----");
               row =  spinoff();
               printrow(row);

               payout = getpay(row,bet);

               if(payout > 0){
                   System.out.println("You won $"+payout);
                   balance += payout;
               }
               else {
                   System.out.println("Sorry you lost this round");
               }
               System.out.println("Do you want play again?(YES/NO): ");
               playagain = sc.next().toUpperCase();

               if(!playagain.equals("Y")){
                   break;
               }
           }
           System.out.println("----- GAME OVER -----");
           System.out.println("Your final balance is ₹"+ balance);
           System.out.println("--------- THANK YOU FOR JOINING US ----------");

    }
    static String[] spinoff(){
        String[] Symbols = {"🍒","🍓","🥭","🍄","‍🍉"};
        String[] row = new String[3];
        Random r = new Random();

        for(int i=0;i<3;i++){
            row[i] = Symbols[r.nextInt(Symbols.length)];
        }
        return row;
    }
    static void printrow(String[] row){
        System.out.println(" " + String.join(" | ",row));

    }
    static int getpay(String[] row,int bet){
        if(row[0].equals (row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "🍒" -> bet * 3;
                case "🍓" -> bet * 4;
                case "🥭" -> bet * 5;
                case "🍄" -> bet * 10;
                case "🍉" -> bet * 20;
                default -> 0;
            };
        }
        else if (row[0].equals (row[1])){
            return switch(row[0]){
                case "🍒" -> bet * 3;
                case "🍓" -> bet * 4;
                case "🥭" -> bet * 5;
                case "🍄" -> bet * 10;
                case "🍉" -> bet * 20;
                default -> 0;
            };
        }
        else if(row[1].equals (row[2])){
            return switch(row[1]){
                case "🍒" -> bet * 3;
                case "🍓" -> bet * 4;
                case "🥭" -> bet * 5;
                case "🍄" -> bet * 10;
                case "🍉" -> bet * 20;
                default -> 0;
            };
        }
        return 0;
    }
}