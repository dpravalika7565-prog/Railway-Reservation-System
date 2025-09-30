package tptyAITS;

public class DemoStrLoops 
{
	public static void remove(String s,String p)
	{
		p=p+s.charAt(0);
		for(int i=1;i<s.length();i++)
		{
			if(s.charAt(i)!=s.charAt(i-1))
			{
				p=p+s.charAt(i);
			}
		}
		System.out.println(p);
	}
	public static void count(String s)

}
