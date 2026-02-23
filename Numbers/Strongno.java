package Numbers;
//145 → 1! + 4! + 5! = 145
public class Strongno {
        public static void main(String args[])
    {
        int n=145;
        int temp=n;
        int sum=0;
        while(n!=0)
        {
            int rem=n%10;
            int fact=1;
            for(int i=1;i<=rem;i++)
            {
                fact=fact*i;
            }
            sum+=fact;
            n=n/10;
        }
        System.out.println(sum==temp ? "Strongno":"No");
    }
    
}
