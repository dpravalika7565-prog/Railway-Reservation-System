package tptyAITS;

public class BinarySearch {
	public static int binarySearch(int [] arr,int target)
	{
		int low=0,high=arr.length-1;
		while(low<=high)
		{
			int mid=low+(high-low)/2;
			if(arr[mid]==target)
				return mid;
			else if(arr[mid]<target)
				low=mid+1;
			else
				high=mid-1;
		}
		return -1;
	}
	public static void main(String[] args)
	{
		int[] numbers={10,20,30,40,50};
		int target=40;
		int result = binarySearch(numbers,target);
		if(result !=-1)
		{
			System.out.println("Element found at index:"+result);
		}
		else
		{
			System.out.println("Element not found in the array");
		}
}
}
