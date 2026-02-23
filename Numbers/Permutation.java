package Numbers;

public class Permutation {
    static int fact(int n)
    {
        int fact=1;
        for(int i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        return fact;
    }
    public static void main(String args[])
    {
        int n=5;
        int r=3;
        if(r>n) System.out.println("Not available");
        long res=fact(n)/fact(n-r);
        System.out.println(res);
    }
    }
    

