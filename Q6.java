import java.util.*;

public class Q6
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double n = sc.nextDouble();
		double discount=0;
		if(n>=5000){
		    discount= n*0.2;
		    System.out.print(n-discount);
		}
		else if(n>=2000){
		    discount= n*0.1;
		    System.out.print(n-discount);
		}
		else{
		    System.out.print("No discount");
		}
		sc.close();
	}
}
