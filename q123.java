//برنامهای بنوسید که 22 عدد را گرفته و اعدادی را که از میانگین 20 عدد وارد شده بیشترند را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[] = new int[20];
        Scanner input = new Scanner(System.in);
        for (int x=0;x<20; x++) {
            System.out.print("Enter[" +(x+1) +"]: ");
            A[x] = input.nextInt();
        }
        int sum = 0;
        for (int x=0;x<20; x++) {
            sum = A[x]+ sum;
        }
        double m = 1.00 *sum/20  ;
        for(int x=0;x<22; x++){
            if(A[x]>m){
                System.out.println(A[x]);
            }
        }
    }
}
