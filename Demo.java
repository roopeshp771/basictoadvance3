class Bank {
    double getInterestRate(){
        return 0.0;
    }
}
class SBI extends Bank{
    double getInterestRate(){
        return 6.5;
    }
}
class HDFC extends Bank{
    double getInterestRate(){
        return 7.0;
    }
}
public class Demo{
public static void main(String[] args){
    SBI obj = new SBI();
    HDFC obj1 = new HDFC();
    System.out.println("SBI Interest Rate:"+obj.getInterestRate());
    System.out.println("HDFC Interest Rate:"+obj1.getInterestRate());
}
}