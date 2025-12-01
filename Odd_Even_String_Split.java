import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     Scanner obj=new Scanner(System.in);
     String s=obj.next();
     String odd="";
     String even="";
     int len=s.length();
     for(int i=0;i<len;i++){
         if((i+1)%2!=0){
             odd+=s.charAt(i);
         }else{
            even+=s.charAt(i);
         }
     }
     System.out.print(odd+" "+even);
    }
}
