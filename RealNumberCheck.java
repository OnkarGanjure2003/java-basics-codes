//check input real number is integer or not
package lecture2;
import java.util.Scanner;
public class RealNumberCheck {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Real Number:");
        double num=sc.nextDouble();
        int num1=(int)num;
        if((num-num1)>0){
            System.out.println("Not Integer");
        }
        else{
            System.out.println("Integer");
        }

    }
}
