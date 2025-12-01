import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int digit,prod=1;
        while(n>0){
            digit=n%10;
            prod*=digit;
            n/=10;
        }
        System.out.print(prod);
    }
}