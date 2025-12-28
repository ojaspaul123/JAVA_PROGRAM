package MINI_PROJECT;
import java.util.Scanner;
public class Timelsape {

        public static void main(String [] args) throws InterruptedException{
            Scanner sc = new Scanner(System.in);
            int time;
            System.out.println("Enter the end time: ");
            time = sc.nextInt();
            for(int i=time;i>0;i--){
                System.out.println(i);
                Thread.sleep(1000);
            }
            System.out.println("HAPPY NEW YEAR!!!");
            sc.close();
        }

}
