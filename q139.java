//برنامه;ای بنویسید که n عدد را گرفته و در آرایه ای ذخیره کند. سپس اعداد اول ، مرکب و فیبوناچی آنها را
//در آرایه هایی مجزا ذخیره کرده و در نهایت هر یک از آرایه های جواب را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter number of digits: ");
        int n=input.nextInt();
        int A[] = new int[n];
        int B[] = new int[n]; //اعداد اول
        int C[] = new int[n]; // اعداد مرکب
        int D[] = new int[n]; // اعداد فیبوناچی
        int iA = 0;
        int iB = 0;
        int iC = 0;
        int iD = 0;
        int cA = n;
        for(int x = 0; x <n; x++){
            System.out.print("Enter A["+(x+1)+"]: ");
            A[x] = input.nextInt();
        }
        while(iA<cA){
            int c =0;
            int a =0;
            int b =1;
            while (a+b<=A[iA]){
                c=a+b;
                a=b;
                if(A[iA]==c){
                    D[iD++]=A[iA];
                }
                b=c;
            }
            int p =0;
            for(int x = 1 ; x <cA; x++){
                if(A[iA]%x==0){
                    p++;
                }
            }
                if(p==2){
                    B[iB++]=A[iA++];
                }
                else{
                    C[iC++]=A[iA++];
                }
        }
        System.out.print("اعداد اول=" + ": ");
        for(int x = 0; x <iB; x++) {
            System.out.println(B[x]);
        }
        System.out.print("\nاعداد مرکب: ");
        for(int y = 0 ; y <iC; y++){
            System.out.println(C[y]);
        }
        System.out.print("\nاعداد فیبو ناچی: ");
        for(int z = 0; z <iD; z++){
            System.out.println(D[z]);
        }

    }
}