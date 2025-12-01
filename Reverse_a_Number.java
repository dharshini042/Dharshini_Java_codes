import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int digit,rev=0;
        while(n>0){
            digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        System.out.print(rev);
    }
}