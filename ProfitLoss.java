//take cost price and selling price of item and tell there is profit or loss and how much
package lecture2;
import java.util.Scanner;
public class ProfitLoss {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Cost Price: ");
        int cp=sc.nextInt();
        System.out.print("Enter Selling Price: ");
        int sp=sc.nextInt();
        if(cp==sp){
            System.out.println("No Profit Or Loss");
        }
        else if(cp>sp){
            System.out.println("Loss");
            System.out.println("Loss Amount: "+(cp-sp));
        }
        else{
            System.out.println("Profit");
            System.out.println("Profit Amount: "+(sp-cp));
        }

    }
}
