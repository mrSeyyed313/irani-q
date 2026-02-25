//برنامهای بنویسید که n عدد را گرفته و اعدادی مانند 1p و 2p را بگیرد اعداد خانه های 1p ام تا 2p ام را حذف کند و در نهایت اعداد باقیمانده را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter number of digits: ");
        int n = input.nextInt();
        int A[]=new int[n];
        int cA=n;
        for(int x = 0; x <cA; x++){
            System.out.print("enter number["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        System.out.print("enter p1: ");
        int p1 =input.nextInt();
        System.out.print("enter p2: ");
        int p2 =input.nextInt();
        int iA=p1;
        while(p2>=iA){
            A[iA]=A[iA+1];
            cA--;
            iA++;
        }
        for(int x = 0; x <cA; x++){
            System.out.print(A[x]+" ");
        }
    }
}