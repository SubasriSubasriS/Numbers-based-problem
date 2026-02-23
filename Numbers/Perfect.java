package Numbers;

public class Perfect {
    public static void main(String[] args) {
        int n=8128;
        int temp=n;
        int sum=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            {
                sum+=i;
            }
        }
        System.out.println(sum==temp ? true:false);
    }
    
}
