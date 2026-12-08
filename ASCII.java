import java.util.Scanner;
public class ASCII {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        if(n>=65 && n<=90){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
