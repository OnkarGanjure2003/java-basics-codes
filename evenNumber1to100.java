//code to print even numbers from 1 to 100
package lecture3;
//public class evenNumber1to100 {
//    public static void main(String[] args) {
//        int count=0;
//        for(int i=1;i<=100;i++){
//            if(i%2==0){
//                System.out.println(i);
//                count++;
//            }
//        }
//        System.out.println("The count of Event numbers from 1 to 100: "+count);
//    }
//}

//using continue statement
public class evenNumber1to100 {
    public static void main(String[] args) {
        int count=0;
        for(int i=1;i<=100;i++){
            if(i%2==1){
                continue;
            }
            System.out.println(i);
            count++;
        }
        System.out.println("The count of Event numbers from 1 to 100: "+count);
    }
}
