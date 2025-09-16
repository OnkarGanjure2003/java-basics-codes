//print series 99,95,91,87,... upto all term which are positive.
package lecture3;
//public class NumberSeries {
//    public static void main(String[] args) {
//        for(int i=99;i>0;i=i-4){
//            System.out.println(i+" ");
//        }
//
//    }
//}

//print series 1,2,4,8... upto n terms.
import java.util.Scanner;
public class NumberSeries {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number of terms you want to print: ");
        int n=sc.nextInt();
        int a=1;
        for (int i = 1; i <=n; i++) {
            System.out.println(a+" ");
            a=a*2;
        }

    }
}
