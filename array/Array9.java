class Array9
{
	public static void main(String[] args)
	{
		int[] arr={15,11,14,13,10,18};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				sum=sum+arr[i];
			}
			
			
		}
		System.out.println("array sum is :"+sum);
	}
}