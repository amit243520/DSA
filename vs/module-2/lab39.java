
public class lab39 {
    //Evaluate the following expression
    // 1 - 2/x + 3/x2 - 4/x3 ...
    public static double power(double x,double p){
        double result=1;
        for(int i=1;i<=p;i++){
            result=result*x;
        }
        return result;
    }
    public static void main(String[] args) {
        int n=5;
        int x=1;

        double result=0.0;
        int sing=1;
        for(int i=1;i<=n;i++){
            result=result+(sing)*(i/power(x,i-1));
            sing=sing*-1;

        }
        System.out.println(result);
    }
}
