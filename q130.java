 //برنامهای بنویسید که یک عدد long را گرفته و معادل آن در مبنای 2 را چاپ کند.
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        long A[] = new long[64];
        int cA = 0;
        Scanner input = new Scanner(System.in);
        long n = input.nextLong();
            while (n>0){
                A[cA]= n%2;
                n=n/2;
                cA++;
            }
            for(int x =cA-1; x >=0; x--){
                System.out.print(A[x]+" ");
            }

    }
}