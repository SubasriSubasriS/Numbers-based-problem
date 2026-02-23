package Numbers;
public class Fibinocci {
    // static int fib(int n)
    // {
    //     if(n<2)
    //     {
    //         return n;
    //     }
    //     return fib(n-1)+fib(n-2);
    // }
    public static void main(String[] args) {
        int n=6;
        // for(int i=0;i<=n;i++)
        // {
        // System.out.println(fib(i));
        // }
        // //specific no System.out.println(n);
        int a=0,b=1,c=0;
      
            for(int i=2;i<=n;i++)
            {
                c=a+b;
                System.out.println(c);
                a=b;
                b=c;
            }
            
        
    }
    
}
