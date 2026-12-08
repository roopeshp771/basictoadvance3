import java.util.Scanner;
public class Evenproductsum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a%2==0 && b%2==0){
            int product = a*b;
            System.out.println("product of sum:"+product);
        } else {
            int sum = a+b;
            System.out.println("sum of product:"+sum);
        }
    }
}
