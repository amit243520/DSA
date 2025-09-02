public class lab42 {
    // print the following pattern 
    // * * * * * 
    // * * * * *
    // * * * * *
    // * * * * *
    public static void main(String[] args) {
        int row=4;
        int col=7;
        for(int i=1;i<=row;i++){
            for(int j=1;j<=col;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        

        
    }
}
