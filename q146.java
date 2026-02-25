//برنامهای بنویسید که n عدد را گرفته سپس عددی مانند m را بگیرد و تعداد تکرارهای m در بین n عدد
//را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n = input.nextInt();
        int A[]= new int[n];
        System.out.print("Enter the m: ");
        int m = input.nextInt();
        int iA=0;
        for(int x = 0; x <n; x++){
            System.out.print("Enter["+(x+1)+"]: ");
            A[x]= input.nextInt();
        }
        int s=0;
        while (iA<n){
            if(m==A[iA]){
                s++;
            }
            iA++;
        }
        System.out.println("تعداد تکرارها"+": "+s);
    }
}