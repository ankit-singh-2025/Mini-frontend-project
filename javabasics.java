import java.util.*;

public class javabasics {
    public static void pal(int n){
        int reverse=0;
        int sum=0;
        while(n>0){
            int remainder=n%10;
           sum+=remainder;
            n=n/10;

        }
    System.out.println("sum of digits is :"+sum);
        }


        public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
      
      System.out.print("enter a number:");
      int n=sc.nextInt();
      pal(n);
    }
}

