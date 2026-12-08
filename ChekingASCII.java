import java.util.Scanner;
public class ChekingASCII {
    public static void main(String[] ares){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n>=48 && n<=57){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
