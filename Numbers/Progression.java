package Numbers;
public class Progression {
    public static void main(String args[])
    {
        int n=9;
        int a=1;
        int d=3;
        int r=4;
        long sum=(n/2)*(2*a+(n-1)*d);
        int gp=(int)(a*(1-Math.pow(r,n))/(1-r));
        System.out.println(sum);
        System.out.println(gp);
    }    
}