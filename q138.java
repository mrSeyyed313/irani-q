//برنامهای بنویسید که n عدد را گرفته و در آرایهای ذخیره کند. سپس اعداد اول و غیر اول آنرا در
//آرایههایی مجزا ذخیره کرده و در نهایت هر یک از آرایههای جواب را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number of digits: ");
        int n = input.nextInt();
        int cA = n;
        int cB = 0;
        int iA = 0;
        int iB = 0;
        int A[] = new int[n];
        int B[] = new int[n];

        for (int x = 0; x < n; x++) {
            System.out.print("Enter[" + (x + 1) + "]: ");
            A[x] = input.nextInt();
        }
        while (iA < cA) {
            int c = 0;
            for (int x = 1; x < A[iA]; x++) {
                if (A[iA] % x == 0) {
                    c++;
                }
            }
            if (c != 2) {
                iA++;
            }
            else {
                B[iB] = A[iA];
                iB++;
                for (int y = iA; y < cA - 1; y++) {
                    A[y] = A[y + 1];
                }
                cA--;
                cB++;
                }

        }
        System.out.print("A: ");
        for(int x = 0; x <cA; x++){
            System.out.print(A[x]);
        }
        System.out.print("\nB: ");
        for(int x = 0; x <cB; x++){
            System.out.print(B[x]);
        }
    }
}
