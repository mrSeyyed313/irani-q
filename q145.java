//برنامهای بنویسید که n عدد را گرفته و m عدد دیگر را بگیرد و اعداد مشترک در دو لیست موجود را پیدا
//کرده و چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of n: ");
        int n = input.nextInt();
        int A[] = new int[n];
        for (int x = 0; x < n; x++) {
            System.out.print("Enter ["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        System.out.print("Enter number of m: ");
        int m = input.nextInt();
        int B[] = new int[m];
        for (int x = 0; x < m; x++) {
            System.out.print("Enter ["+(x+1)+"]: ");
            B[x] = input.nextInt();
        }
        int cC =0;
        int C[] = new int [n+m];
        for (int x = 0; x < n; x++) {
            for(int y = 0; y < m; y++) {
                if(A[x] == B[y]) {
                    C[cC] = A[x];
                    cC++;
                }
            }
        }
        for(int x = 0; x < cC; x++) {
            System.out.print(C[x] + " ");
        }
    }
}