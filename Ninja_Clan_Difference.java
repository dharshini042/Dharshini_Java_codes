import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner (System.in);
       int n1=obj.nextInt();
       int n2=obj.nextInt();
      
       System.out.print( Math.abs(n1-n2));
    }
}
