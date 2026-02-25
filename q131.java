//برنامه ای بنویسید که 20 عدد را گرفته و عدد خانه 3 ام آنرا حذف کند. )شیفت اعداد و کم کردن از تعداد کل اعداد( و در نهایت اعداد باقیمانده را چاپ کند.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[]= new int[20];
        Scanner input = new Scanner(System.in);
        for(int x=0;x<20;x++){
            System.out.print("Enter["+ (x+1)+"]: ");
            A[x]=input.nextInt();
        }
        for(int x = 2; x <19; x++){
            A[x]=A[x+1];
            System.out.print(A[x]);
        }
    }
}