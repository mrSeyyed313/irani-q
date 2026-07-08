//برنامهای بنویسید که n عدد را گرفته سپس عددی که بیشترین تکرار را دارد چاپ کند
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of digits: ");
        int n = input.nextInt();
        int A[]=new int[n];
        for ( int x=0;x<n;x++){
            System.out.print("Enter["+(x+1)+"]: ");
            A[x]=input.nextInt();
        }
        int max=0;
        for(int x = 0; x <n; x++){
            int p=0;
            for(int y = 0; y<n; y++){
                if(A[x]==A[y]){
                    p++;
                }
            }
            if(p>max){
                max=p;
            }
        }
        System.out.println(max);
    }
}