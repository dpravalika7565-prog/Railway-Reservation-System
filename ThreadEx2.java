package tptyAITS;
import java.util.concurrent.ExecutorService;
class Task implents Runnable
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName()+"is executing a task. ");
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedExecption e)
		{
			System.out.println("Thread interrupted:" +e);
		}
	}
}
