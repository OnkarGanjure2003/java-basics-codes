//Code to print Arithmetic Progression 2,5,8,11,14....
package lecture3;
import java.util.Scanner;
public class ArithmeticIncrementBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Term Count : ");
        int n=sc.nextInt();
        for(int i=2;i<=3*n-1;i=i+3){
            System.out.print(i+" ");
        }
    }
}
