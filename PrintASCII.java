import java.util.Scanner;
public class PrintASCII {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int num = obj.nextInt();
        char ch = (char)num;
        System.out.println(ch);
    }
}
