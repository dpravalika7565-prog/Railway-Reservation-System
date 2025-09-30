package tptyAITS;
class MyThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Threads:"+i);
			try
			{
				Thread.sleep(1500);
			}
			catch(InterruptedException e)
			{
				System.out.println(e);
			}
		}
	}
}
public class ThreadEx1 {
	public static void main(String[] args)
	{

		MyThread t1 = new MyThread();
		t1.start();
		for(int i=1;i<=5;i++)
		{
			System.out.println("Main:"+i);
			try
			{
				Thread.sleep(500);
			}
			catch(InterruptedException e)
			{
				System.out.println(e);
			}
		}
	}
}
