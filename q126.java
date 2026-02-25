//برنامهای بنویسید که 20 عدد را گرفته و اعدادی را که در سری فیبوناچی وجود داشته و از میانگین بیشترند را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[]= new int[20];
        Scanner input = new Scanner(System.in);
        int c=0;
        int sum =0;
        for(int x=0;x<20;x++) {
            System.out.print("Enter number[" + (x + 1) + "]: ");
            A[x] = input.nextInt();
            sum += A[x];
        }
        double m =sum/20.00;
        for(int x=0;x<20;x++){
            int a= 0;
            int b= 1;
            while (a+b<=A[x]){
                c=a+b;
                a=b;
                b=c;
                }
                if(c==A[x]&&m<A[x]){
                    System.out.println(A[x]+"   ");
        }
        }
    }
}