//برنامهای بنویسید که n عدد را گرفته و تعداد تکرارهای هر عدد را در یک آرایه متناظر دیگر قرار دهد
import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of digits: ");
        int n = input.nextInt();
        int A[]= new int [n];
        int B[]= new int [n];
        for(int x = 0; x <n; x++){
            System.out.print("Enter number["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        for(int x = 0; x <n; x++){
            int p=0;
            for(int y = 0; y <n; y++){
                if(A[x]==A[y]){
                    p++;
                }
                B[x]=p;
            }
        }
        for(int y = 0; y <n; y++){
            System.out.print(A[y]+" ");
        }
        for(int x = 0; x <n; x++){
            System.out.print("/"+B[x]+" ");
        }
    }
}