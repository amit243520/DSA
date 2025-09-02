public class lab36 {
    // print the following series
    //1 1 6 4 11 9 16 16 21 25 ....
    public static void main(String []abg){
        int n=7;
        int a=1;
        int b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+"\t");
            a=a+5;
            b=i*i;
            System.out.print(b+"\t");
        }
    }
}
