import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       String s=obj.next();
       boolean flag=true;
       for(int i=0;i<s.length();i++){
           for(int j=s.length()-1;j>=0;j--){
             if(i+j==s.length()-1){
              if(s.charAt(i)!=s.charAt(j)){
                 
                 flag=false;
                  
              }
             }
             
              }
               
           }
           if(flag){
                System.out.println("yes");
           }
           else{
                System.out.println("no");
           }
       } 
    }
