package Numbers;

public class Power {
    public static void main(String[] args) {
        int n=5;
        int a=2;
        int pow=1;
        // nearest power
        for(int i=1;i*i<=n;i++)
        {
            pow*=a;
        }
        System.out.println(pow);
        //exact power
        int res=1;
        for(int i=1;i<=n;i++)
        {
            res*=a;
        }
        System.out.println(res);

    }
    
}
