//برنامهای بنویسید که n عدد را گرفته سپس در خانه بعدی هر عدد تعداد مقسوم علیههای آنرا قرار داده و
//در نهایت کل اعداد موجود در آرایه را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of digits: ");
        int n = input.nextInt();
        int A[]= new int [2*n];
        for(int x=0;x<(2*n) ; x=x+2){
            System.out.print("Enter number: ");
            A[x]= input.nextInt();
        }
        for(int x = 0; x <(2*n) ; x = x +2){
            int s=0;
            for(int y = 1; y <A[x] ; y = y +2){
                if(A[x]%y==0){
                    s++;
                }
            }
            A[x+1]=s;
        }
        for(int x = 0; x <(2*n) ; x++){
            System.out.print(A[x]+" ");
        }
    }
}