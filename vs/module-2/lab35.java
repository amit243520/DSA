public class lab35 {
    // print the fibonocii series
    public static void main(String []abg){
        int n=10;
        int a=0;
        int b=1;
        System.out.print(a+"\t"+b+"\t");
        for(int i=1;i<=n-2;i++){
            int next=a+b;
            System.out.print(next+"\t");
            a=b;
            b=next;
        }
    }
}
