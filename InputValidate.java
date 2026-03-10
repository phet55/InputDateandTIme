import java.util.Scanner;
public class InputValidate{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int age =-1;
        while (age < 0 || age > 150){
            System.out.println("Input age(0-150):");
            age = sc.nextInt();
        }
        System.out.println("Register Successful!!! \n You age is "+age);
    }
}