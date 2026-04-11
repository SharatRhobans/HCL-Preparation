import java.util.*;

public class Q14 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double salary =sc.nextDouble();
        double tax=0;
        if(salary>100000){
            tax= salary*0.3;
            System.out.print(salary-tax);
        }
        else if(salary>50000){
            tax= salary*0.2;
            System.out.print(salary-tax);
        }
        else{
            tax= salary*0.1;
            System.out.print(salary-tax);
        }
        sc.close();
    }
}
