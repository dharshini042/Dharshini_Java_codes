import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int N=obj.nextInt();
       int res=((N/10)+1)*10;
       System.out.print(res);
    }
}