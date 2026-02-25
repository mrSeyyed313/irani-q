//برنامه ای بنویسید که n عدد را گرفته و عددی مانند m را بگیرد و m های موجود در بین n عدد را حذف کند و در نهایت اعداد باقیمانده را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("please enter number of digits: ");
        int n= input.nextInt();
        int A[] = new int[n];
        int cA = n;
        int iA =0;
        System.out.print("please enter m: ");
        int m= input.nextInt();
        for (int x = 0; x < n; x++) {
            System.out.print("please enter ["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        while (iA < cA) {
            if(m!=A[iA]) {
                iA++;
            }
            else{
                for( int x=iA; x<cA-1; x++){
                    A[x]=A[x+1];
                }
                cA--;
                }
        }
        for (int x = 0; x < cA; x++) {
            System.out.print(A[x]+" ");
        }
    }
}