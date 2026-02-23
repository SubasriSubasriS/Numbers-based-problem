package Numbers;

public class Abundantno {
    public static void main(String args[])
    {
        int n=12;
        int temp=n;
        int sum=0;
        for(int i=1;i<=n/2;i++)
        {
            if(n%i==0)
            {
                sum+=i;
            }
        }
        System.out.println(sum);
        System.out.println(sum>temp ? "Abundant ":"Not Abundant");
    }
    
}
