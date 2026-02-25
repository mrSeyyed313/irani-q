//برنامه ای بنویسید که n عدد را گرفته و عددی مانند m را بگیرد n عدد را m خانه به جلو شیفت دهد.(چرخشی) و در نهایت اعداد باقیمانده را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number of digits: ");
        int n = input.nextInt();
        int A[]=new int[n];
        System.out.print("Please enter m: ");
        int m = input.nextInt();
        for(int x=0;x<n;x++){
            System.out.print("Enter["+(x+1)+"]: ");
            A[x]=input.nextInt();
        }
        for(int y=0;y<m ;y++){
            int temp=A[n-1];
            for(int x=n-2;x>=0;x--){
                A[x+1]=A[x];
            }
            A[0]=temp;
        }
        for(int x=0;x<n;x++){
            System.out.print(A[x]+" ");
        }

    }
}