//رنامهای بنویسید که 10 عدد را گرفته سپس آنها را 3 خانه به جلو شیفت دهد. )به صورت چرخشی( و در نهایت اعداد باقیمانده را چاپ کند
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int A[]= new int[10];
        Scanner input = new Scanner(System.in);
        for(int x=0;x<10;x++){
            System.out.print("Please enter a number["+(x+1)+"]: ");
            A[x]= input.nextInt();
        }
        for(int y=0;y<3;y++){
            int temp = A[9];
            for(int x = 8; x>=0; x--){
                A[x+1]=A[x];
            }
            A[0]= temp;
        }
        for(int x = 0; x <10; x++){
            System.out.println(A[x]);
        }
    }
}