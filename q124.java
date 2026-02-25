//برنامهای بنوسید که 20 عدد را گرفته و تعداد اعدادی را که از میانگین اعداد بیشترند را چاپ کند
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
        int n=0;
        double m = 1.00 *sum/20  ;
        for(int x=0;x<20; x++){
            if(A[x]>m){
                n=n+1;
            }
        }
        System.out.println(n);
    }
}
