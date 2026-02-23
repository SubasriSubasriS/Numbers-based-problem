package Numbers;

public class Harshad {
    public static void main(String args[])
    {
        int n= 378;
        int temp=n;
        int sum=0;
        while(n!=0)
        {
            int rem=n%10;
            sum+=rem;
            n/=10;
        }
        System.out.println((temp%sum==0) ? "Harshad":"Not Harshad");

    }
    
}
