import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
  Scanner obj=new Scanner(System.in);
  double l=obj.nextDouble();
  double b=obj.nextDouble();
  double res=l*b;
  double truncate=Math.floor(res*100000)/100000.0;
  System.out.printf("%.5f",truncate);
  
  
    }
}
