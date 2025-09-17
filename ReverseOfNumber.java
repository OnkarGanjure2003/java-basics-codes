//code to print reverse of number
package lecture3;
import java.util.Scanner;
public class ReverseOfNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n=sc.nextInt();
        int number=n;
        int reverse=0;
        int digit=0;
        while(n>0){
            digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
        System.out.println("Reverse Number is: "+reverse);
        System.out.println("Sum of number and its reverse: "+(number+reverse));

    }
}
