package dhruva;
import java.util.Scanner;
public class Program2 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a value");
	int A = sc.nextInt();
	System.out.println(" Enter a value");
	int B= sc.nextInt();
	Add(A,B);
	Sub(A,B);
	divi(A,B);
	}
	static void Add(int A,int B){
  int sum=A+B;
  System.out.println("sum:"+sum);
	}
	static void Sub(int A,int B){
int Sub=A-B;
System.out.println("Sub:"+Sub);
	}
	static void divi(int A,int B){
		int division= A/B;
		System.out.println("division:"+division);
		
	}
}