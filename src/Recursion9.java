public class Recursion9 {
    public static int optimizedPower(int a,int n){
        if(n==0){
            return 1;
        }
        int halfPower=optimizedPower(a,n/2);
        int halpPowerSq=halfPower*halfPower;
        if(n%2!=0){
            halpPowerSq=a*halpPowerSq;
        }
        return halpPowerSq;
    }
    public static void main(String[] args) {
        int a=2;
        int n=10;
        System.out.println(optimizedPower(a,n));
    }
}
