package Numbers;

import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int rev=0;
        int d=String.valueOf(n).length();
        while(temp!=0)
        {
            int rem=temp%10;
            rev+=(int)Math.pow(rem,d);
            temp/=10;

        }
        System.out.println(rev==n ? true:false);
    }
    
}

    

