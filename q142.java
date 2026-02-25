//برنامهای بنویسید که n عدد را گرفته سپس اعدادی مانند m و k را بگیرد و در خانه k ام از آرایه عدد m
//را درج کند
import java.security.SecureRandom;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n = input.nextInt();
        System.out.print("Enter m: ");
        int m = input.nextInt();
        System.out.print("Enter k: ");
        int k = input.nextInt();
        int A[] = new int [n];
        for (int x=0;x<n;x++) {
            System.out.print("Enter["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        A[k]= m;
        for (int x=0;x<n;x++) {
            System.out.print(A[x]+" ");
        }
    }
}