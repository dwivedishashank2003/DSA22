public class Recursion4 {
    public static int printNatural(int n){
        if(n==1){
            return 1;
        }
        int snm=printNatural(n-1);
        int fn=n+snm;
        return fn;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.print(printNatural(n));
    }
}
