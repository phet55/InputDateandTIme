import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Inpu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter gender (male = 1, female = 0): ");
        int gender = sc.nextInt();

        System.out.println("Your name is: " + name);
        if (age >=18){
            System.out.print("Your can vote");
        } else {
            System.out.println("Your cant vote");
        }
        System.out.println("Your age is: " + age);

        if (gender == 1) {
            System.out.println("Your Male");
        } else {
            System.out.println("Your Female");
        }
       
        // System.out.println("Your gender is: " + gender);

        LocalDateTime now = LocalDateTime.now();
        System.out.println("Now: " + now);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedDate = now.format(formatter);
        System.out.println("Formatted: " + formattedDate);
    }
}