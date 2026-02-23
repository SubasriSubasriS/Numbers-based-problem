package Numbers;
import java.util.*;
public class PalindromeRange {
    static boolean Palindrome(int n)
    {
        int temp=n;
        int rev=0;
        while(temp!=0)
        {
            int rem=temp%10;
            rev=rev*10+rem;
            temp/=10;

        }
        if(n==rev)
        {
            return true;
        }
        else{
            return false;
        }
       
    }
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int r=sc.nextInt();
        for(int i=l;i<=r;i++)
        {
            if(Palindrome(i))
            {
                System.out.println(i);

            }
        }

    }
    
}
