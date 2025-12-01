import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       
      
        Scanner obj = new Scanner(System.in);
        String s = obj.next();
        boolean flag=false;
        String a="aeiou";
       
        for(int i=0;i<s.length();i++){
            for(int j=0;j<a.length();j++){
             if(s.charAt(i)==a.charAt(j)){
                flag=true;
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