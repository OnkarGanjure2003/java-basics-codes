//code to print power
package lecture3;
import java.util.Scanner;
public class aRaiseTob {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int a=sc.nextInt();
        System.out.print("Enter Number: ");
        int b=sc.nextInt();
        int result=1;
        while(b>0){
            result=result*a;
            b--;
        }
        System.out.println(result);

    }
}
