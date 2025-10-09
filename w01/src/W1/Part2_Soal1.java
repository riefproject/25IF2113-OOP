package W1;

import java.util.Scanner;

public class Part2_Soal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for(int i = 0; i < T; ++i){
            String s = sc.next();
            try{
                long n = Long.parseLong(s);
                System.out.println(n + " can be fitted in:");
                if(n >= Byte.MIN_VALUE && n <= Byte.MAX_VALUE) System.out.println("* byte");
                if(n >= Short.MIN_VALUE && n <= Short.MAX_VALUE) System.out.println("* short");
                if(n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE) System.out.println("* int");
                if(n >= Long.MIN_VALUE && n <= Long.MAX_VALUE) System.out.println("* long");
            }
            catch(Exception e){
                System.out.println(s + " can't be fitted anywhere.");
            }
        }
    }
}
