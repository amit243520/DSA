public class lab45 {
    public static void main(String[] args) {
           int row=5;
           int space=20;
         int star=1;
        for(int i=1;i<=row;i++){
            for(int k=1;k<=space;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=star;j++){
                System.out.print(" * ");
            }
            System.out.println();
             space=space-2;
            star=star+1;
           
        } 
    }
}
