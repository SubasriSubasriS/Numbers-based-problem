package Numbers;

public class Greatest2 {
    public static void main(String args[])
    {
        int n1=1;
        int n2=3;
        int n3=5;
        if(n1>n2 && n1>n3)
        {
            System.out.println(n1);
        }
        else if(n2>n1 && n2>n3)
        {
            System.out.println(n2);
        }
        else
        {
            System.out.println(n3);
        }
    }
    
}
