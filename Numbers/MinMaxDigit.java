package Numbers;

public class MinMaxDigit {
    public static void main(String args[])
    {
        int n=2746;
        int min=9;;
        int max=0;
        while(n!=0)
        {
            int rem=n%10;
            min=Math.min(min,rem);
            max=Math.max(max,rem);
            n/=10;
        }
        System.out.println(min+" "+max);
    }
    
}
