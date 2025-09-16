//code to print number is composite or not
package lecture3;
import java.util.Scanner;
public class CompositeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number you want to check for composite: ");
        int n=sc.nextInt();
        boolean flag=true;
        for(int i=2;i<Math.sqrt(n);i++){
            if(n%2==0){
                flag=false;
                break;
            }

        }
        if(n==1){
            System.out.println("not prime and not composite");
        }
        else if(flag==true){
            System.out.println("Prime or Not Composite");
        }
        else{
            System.out.println("Composite");
        }
    }
}
