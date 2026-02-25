//برنامه ای بنوسید که 22 عدد را گرفته سپس آنها را از آخر به اول چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[] = new int[22];
        Scanner input = new Scanner(System.in);
        for (int x = 0; x <22; x++) {
            System.out.println("Enter A[" + (x+1)+"]: ");
            A[x] = input.nextInt();
        }
        for (int x=21; x>=0; x--) {
            System.out.print(A[x]);
        }
    }
}