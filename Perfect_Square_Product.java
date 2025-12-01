import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int N=obj.nextInt();
        int M=obj.nextInt();
        int prod=N*M;
        int r=(int)Math.sqrt(prod);
        if(r*r==prod){
            System.out.print("yes");
        }
        else{
            System.out.print("no");
        }
        
        
    }
}