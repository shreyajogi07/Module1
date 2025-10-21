class Program13
{
	static boolean verify(int n)
	{
		if(n%2==0)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	public static void main(String[] args)
	{
		System.out.println("status:"+verify(10));
		System.out.println("status:"+verify(15));
	}
}