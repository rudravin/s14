import java.util.Scanner;

class ZeroNumberException extends Exception {
    ZeroNumberException(String msg) {
        super(msg);
    }
}

public class s141{
    static boolean isPrime(int n) {
        if(n < 2) 
        return false;
        for(int i=2; i<=Math.sqrt(n); i++)
         {
            if(n % i == 0)
             return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        try {
            if(num == 0)
                throw new ZeroNumberException("Number is 0");
            
            if(isPrime(num))
                System.out.println(num + " is Prime");
            else
                System.out.println(num + " is Not Prime");
                
        } catch(ZeroNumberException e) {
            System.out.println(e.getMessage());
        }
        
        sc.close();
    }
}
