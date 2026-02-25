//برنامهای بنویسید که n عدد را گرفته سپس عددی مانند m را بگیرد و محل خانههای عدد m را در بین n عدد چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n = input.nextInt();
        int A[]= new int[n];
        for(int x=0;x<n;x++ ){
            System.out.print("please enter["+(x+1)+"]: ");
            A[x]=input.nextInt();
        }
        System.out.print("please enter your number of m: ");
        int m=input.nextInt();
        for(int x =1; x <n; x++){
            if(A[x]==m){
                System.out.println(x);
            }
        }

    }
}