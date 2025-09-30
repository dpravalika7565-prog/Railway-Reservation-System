package tptyAITS;
public class DemoRc 
{
	public static int rSumUptoN(int n)
	{
		if(n==0)
			return 0;
			return n+rSumUptoN(n);
			public static void main(String[] args)
		 {
			int m=10;
			System.out.println("Sum upto 10 is:"+rSumUptoN(m));
		}
	} 
}
