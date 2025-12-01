import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        
        Scanner obj = new Scanner(System.in);
        int n=obj.nextInt();
        int count=0;
     for(int i=1;i<n/2;i++){
         if(n%i==0){
             count++;
         }
     }
         if(count>1){
             System.out.println("no");
         }
         else{
             System.out.println("yes");
         }
     
      
       
    }
}