import java.util.Scanner;
import java.util.Random;

public class guess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rdc = new Random();

        int numc = rdc.nextInt(100); 
        int inputnum;
        int count = 0;
        int scor =100;
        boolean result = true;


        while (result) {
            System.out.print("Input number: ");
            inputnum = sc.nextInt();

            if (inputnum > numc) {
                System.out.println("Too high");
                count++;
            } else if (inputnum < numc) {
                System.out.println("Too low");
                count++;
            } else {
                count++;
                result = false;
            }
        }
       int end = scor-count;
        System.out.println("Congrats! You guessed in " + count + " times.");
        System.out.println("Your scor is " +end);
    }
}