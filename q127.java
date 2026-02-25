//برنامه ای بنویسید که n عدد را گرفته و آنها را از آخر به اول چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("please enter The number of digits: ");
        int n = input.nextInt();
        int A[]= new int[n];
        for(int x=0;x<n;x++){
            System.out.print("Enter number[ "+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        for(int x = n-1; x >=0; x--){
            System.out.print(A[x]+" ");
        }

    }
}