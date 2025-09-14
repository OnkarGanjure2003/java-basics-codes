package lecture2;
import java.util.Scanner;
public class GreaterNumberFromThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number1 : ");
        int num1=sc.nextInt();
        System.out.print("Enter number2 : ");
        int num2=sc.nextInt();
        System.out.print("Enter number3 : ");
        int num3=sc.nextInt();
        if(num1>num2){
            if(num1>num3){
                System.out.println("Num1 is greater");
            }
            else{
                System.out.println("Num3 is greater");
            }
        }
        else{
            if(num2>num3){
                System.out.println("Num2 is greater");
            }
            else{
                System.out.println("Num3 is greater");
            }
        }
    }
}
