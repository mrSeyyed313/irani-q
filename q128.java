//برنامهای بنویسید که n عدد را گرفته و عددی مانند m را بگیرد و تعداد تکرارهای عدد m را در بین n عدد چاپ کند.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int S=0;
        Scanner input = new Scanner(System.in);
        System.out.print("please enter The number of digits: ");
        int n = input.nextInt();
        int A[]= new int[n];
        for( int x=0;x<n;x++){
            System.out.print("please enter number["+(x+1)+"]: ");
            A[x]= input.nextInt();
        }
        System.out.print("please enter your number of comparison: ");
        int m = input.nextInt();
        for( int x=0;x<n;x++){
            if(A[x]==m){
                S++;
            }
        }
        System.out.println(S);

    }
}