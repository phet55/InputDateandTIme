import java.util.Scanner;
public class guess{
    public static void main (String[] args){
        Scanner sc =new Scanner(System.in);
        int numc =5;
        int inputnum;
        boolean result = true ;

        while(result){
            System.out.print("input number ");
            inputnum =sc.nextInt();
            if(inputnum > numc){
                System.out.println("too much");
            }else if(inputnum < numc){
                System.out.println("lower");
            }else {
                result =false;
            }
        }
        System.out.print("Congread");

    }
}