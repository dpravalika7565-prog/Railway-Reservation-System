package tptyAITS;
import java.util.Scanner;
public class RecCharFreaqCnt
{
	public static int CntChr(String str,char ch)
	{
		if(str.isEmpty())
		{
			return 0;
		}
		int count=(str.charAt(0)==ch)?1:0;
		return count+CntChr(str.substring(1),ch);
	}
	public static void main(String[] args)
	{
		Scanner SC=new Scanner(System.in);
		int c=CntChr("madras",'c');
		System.out.println(c);
	}
}