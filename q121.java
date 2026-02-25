//برنامه ای بنوسید که 3 عدد را گرفته سپس آنها را از آخر به اول چاپ کند.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[]= new int[5];
        Scanner input =new Scanner(System.in);
        for(int x=0;x<5;x++){
            System.out.print("please Ener your numbers: ");
            System.out.print("Enter A[" +(x+1)+ "]: ");
            A[x]=input.nextInt();
        }
        for(int x=4;x>=0;x--){
            System.out.print(A[x]);
        }
    }
}

