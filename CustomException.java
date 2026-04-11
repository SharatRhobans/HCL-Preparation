import java.util.*;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class CustomException {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int withdraw = sc.nextInt();

        try{
            if(withdraw > balance){
                throw new InsufficientFundsException("Error: Insufficient funds for withdrawal.");
            }
            else{
                System.out.println("Withdrawal successful. Remaining balance: " + (balance - withdraw));
            }
        }
        catch(InsufficientFundsException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}