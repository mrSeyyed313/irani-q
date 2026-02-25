//برنامه ای بنویسید که n عدد را گرفته و در آرایه ای ذخیره کند. سپس اعداد مثبت و منفی آنرا در
//آرایه هایی مجزا ذخیره کرده و در نهایت هر یک از آرایههای جواب را چاپ کند.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number of digits: ");
        int n = input.nextInt();
        int cA =n;
        int cB =0;
        int iA=0;
        int iB=0;
        int A[] = new int[n];
        int B[] = new int[n];
        for(int x = 0; x <n; x++){
            System.out.print("Enter["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        while(iA<cA){
            if(A[iA]>=0){
                iA++;
            }
            else{
                B[iB]=A[iA];
                iB++;
                for(int x = iA; x <cA-1; x++){
                    A[x]=A[x+1];
                }
                cA--;
                cB++;
            }
        }
        System.out.println("A: ");
        for(int x = 0; x <cA; x++){
            System.out.print(A[x]+" ");
        }
        System.out.println("\nB: ");
        for(int x = 0; x <cB; x++){
            System.out.print(B[x]+" ");
        }

    }
}
