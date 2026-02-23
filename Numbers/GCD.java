package Numbers;

public class GCD {
    
    public static void main(String args[])
    {
        int a=20;
        int b=28;
        int x=a;
        int y=b;
        while(b!=0)
        {
            int temp=b;
            b=a%b;
            a=temp;
        }
        int gcd=a;
        int lcm=(x*y)/gcd;
        System.out.println(lcm);
        System.out.println(gcd);
    }
    
}
