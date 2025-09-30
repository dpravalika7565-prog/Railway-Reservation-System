package tptyAITS;
abstract class Calculator
{
	abstract int addNumbers(int a,int b);
	int subtractNumbers(int a,int b)
	{
		return a-b;
	}
}
interface Multiplication
{
	int MultiplyNumbers(int a,int b);
}
interface Division
{
	int divideNumbers(int a,int b);
}
class MathOperation extends Calculator implements Multiplication,Division
{
	int addNumbers(int x,int y)
	{
		return x+y;
	}
	public int multiplyNumbers(int a,int b)
	{
		return a*b;
	}
	public int divideNumbers(int a,int b)
	{
		return a/b;
	}
}
public class AbstractInterfaceEx {

	public static void main(String[] args) {
		MathOperation  math = new MathOperation();
		int sum = math.addNumbers(10,5);
		int difference = math.subtractNumbers(10,5);
		int product= math.MultiplyNumbers(10,5);
		int div = math.divideNumbers(10,5);
		System.out.println("Addition:"+sum);
		System.out.println("subtraction:"+difference);
		System.out.println("Multiplication:"+product);
		System.out.println("Division:"+div);
	}

}
