package tptyAITS;
import java.util.Scanner;
public class RecSum {

	public static int sumInputs(Scanner sc,int n) 
	{
		if(n==0)
		{
			return 0;
		}
		int num=sc.nextInt();
		return num+sumInputs(sc,n-1);

	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter how many numbers:");
		int n = sc.nextInt();
		System.out.println("Enter"+ n +"numbers:");
		int tot = sumInputs(sc,n);
		System.out.println("sum="+tot);
		float avg =tot/n;
		System.out.println("Average ="+avg);
	}

}
