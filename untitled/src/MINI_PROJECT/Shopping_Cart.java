package MINI_PROJECT;

import java.util.Scanner;
public class Shopping_Cart {
      public static void main(String [] args){
          Scanner scanner = new Scanner(System.in);
          String items;
          Double price;
          int qty;
          System.out.print("what would you want?: ");
          items = scanner.nextLine();
          System.out.println(items);

          System.out.print("what is the price?: ");
          price = scanner.nextDouble();
          System.out.println(price);

          System.out.print("how many do you want?: ");
          qty = scanner.nextInt();
          System.out.println(qty);

          Double Total = price * qty;
          System.out.print(Total);
          
          scanner.close();

      }
}
