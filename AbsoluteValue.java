//Take Integer Input and print Absolute Value
package lecture2;
import java.util.Scanner;

//public class AbsoluteValue {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.print("Enter integer:");
//        int num=sc.nextInt();
//        if(num<0){
//            System.out.println("Absolute Value of Given Integer is "+-num);
//        }
//        else{
//            System.out.println("Absolute Value of Given Integer is "+num);
//        }
//    }
//}

//by using if
public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter integer:");
        int num=sc.nextInt();
        if(num<0){
            num=-num;
        }
        System.out.println("Absolute Value of Given Integer is "+num);
    }
}