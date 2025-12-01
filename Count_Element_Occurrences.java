import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        boolean flag=false;
        int count=0;
        int n=obj.nextInt();
        int k=obj.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
           arr[i]=obj.nextInt();
        }
         for(int i=0;i<n;i++){
          if(arr[i]==k){
              count++;
              flag=true;
          }
          
          
        }
     if(flag){
         System.out.print(count);
     }
     else{
          
          System.out.print("-1");
     }
        
    }
}