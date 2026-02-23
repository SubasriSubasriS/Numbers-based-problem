package Numbers;

public class Automorphic {
    public static void main(String[] args) {
       int n = 76;
int sq = n * n;

int digits = String.valueOf(n).length();
int mod = (int)Math.pow(10, digits);

if (sq % mod == n)
    System.out.println("Automorphic");
else
    System.out.println("Not Automorphic");
}

}
   
