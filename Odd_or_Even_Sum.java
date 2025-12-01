/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        int n = obj.nextInt();
        int n2 = obj.nextInt();

        int sum = n + n2;

        if (sum % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }

       
    }
}

   