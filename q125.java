//برنامهای بنویسید که 20 عدد را گرفته و اعدادی را که اول بوده و از میانگین بیشترند را چاپ کند.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[] = new int[20];
        Scanner input = new Scanner(System.in);
        for(int x = 0;x<20;x++){
            A[x] = input.nextInt();
        }
        int sum = 0;
        for(int x=0;x<20;x++){
            sum += A[x];
        }
        double m = 1.00*sum/20;
        for(int x = 0; x <20; x++){
            int c=0;
            for(int y=1;y<=A[x];y++){
                if(A[x] % y==0){
                    c++;
                }
                }
            if(c==2&&A[x]>m){
                System.out.println(A[x]);
            }
        }
    }
}