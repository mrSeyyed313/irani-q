//برنامهای بنویسید که n عدد را گرفته و در آرایه ذخیره کرده سپس اعداد موجود در آرایه را بر اساس میانه
//آن جابجا کند )اولی با آخری ، دومی با یکی مانده به آخری و...( و در نهایت آرایه جواب را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of digits: ");
        int n = input.nextInt();
        int L=0;
        int R=n-1;
        int A[]=new int[n];
        for(int x=0;x<n;x++){
            System.out.print("Please enter["+(x+1)+"]: ");
            A[x]=input.nextInt();
        }
        while(L<=R){
            int temp=A[L];
            A[L]=A[R];
            A[R]=temp;
            L++;
            R--;
        }
        for(int x = 0; x <n; x++){
            System.out.print(A[x]+" ");
        }
    }
}