public class Power {
    public static double myPow(double x, int n) {
        long power = n;
        if(power < 0){
            power = -power;
        }
        double result = helper(x, power);
        if(n < 0){
            return 1/result;
        }
        return result;
    }

    private static double helper(double x, long power){
        if(power == 0){
            return 1;
        }

        double half = helper(x,power/2);
        if(power % 2 == 0){
            return half * half;
        }else{
            return half * half * x;
        }
    }

    public static void main(String[] args) {
        double x = 2;
        int n = 10;
        System.out.println(myPow(x,n));
    }
}
