//Code to count digits of number
package lecture3;
import java.util.Scanner;
public class CountDigitsOfNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num=sc.nextInt();
        if(num==0){
            num+=1;
        }
        int count=0;
        while(num>0){
            num=num/10;
            count++;
        }
        System.out.println("The digit count is: "+count);
    }
}
