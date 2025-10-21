class Array14
{
	public static void main(String[] args)
	{
		int[] arr={12,11,15,14,16,17,18,15};
		int element=14;
		boolean flag=false;
		for (int i=0;i<arr.length;i++)
		{
			if(arr[i]==element)
			{
				System.out.println(element+" value found");
				flag=true;
			}
			
		}
		if(flag==false)
			{
				System.out.println(element+"not found");
			}
		
	}
}