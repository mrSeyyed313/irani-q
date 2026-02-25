//برنامهای بنویسید که n عدد را گرفته و اعداد زوج موجود در آن را حذف کرده و اعداد نهایی را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n=input.nextInt();
        int A[]=new int[n];
        int B[]=new int[n];
        int iA =0;
        int iB =0;
        int cB =0;
        int cA=n;
        for (int x = 0; x <n; x++) {
            System.out.print("Enter[" + (x+1) + "]: ");
            A[x]=input.nextInt();
        }
        while(iA<cA) {
            if(A[iA]%2==0){
                B[iB]=A[iA];
                iB++;
                cB++;
                for(int x = iA; x <cA-1; x++) {
                    A[x]= A[x+1];
                }
                cA--;
            }
            else{
                iA++;
                
            }
        }
        for(int x = 0; x < cA; x++) {
            System.out.print(A[x]+" ");
        }

    }
}