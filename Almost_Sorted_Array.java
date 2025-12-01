import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int n=obj.nextInt();
       int []arr=new int[n];
       int count=0;
       int index=-1;
       for(int i=0;i<n;i++){
           arr[i]=obj.nextInt();
       }
       
       for(int i=0;i<n-1;i++){
           if(arr[i]>arr[i+1]){
               count++;
               index=i;
               
           }
       }
       if(count==1){
             System.out.print(index);
       }
       else{
         System.out.print("-1");
       }
    }
}