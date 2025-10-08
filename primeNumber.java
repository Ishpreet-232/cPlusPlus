import java.util.Scanner;

public class primeNumber {
    public static void main(String[] args) {
        Scanner so = new Scanner(System.in);
        int n = so.nextInt();
        int k=0;
        for( int i =2;i<=n;i++){
            if(n%i==0){
                k++;
            }
        }
        if(k==1){
            System.out.println(n+" is a prime number");
        }
        else{
            System.out.println(n+" is not a prime number");
        }
        so.close();
    }
}
