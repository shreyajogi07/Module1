class Program15
{
	static int square(int n)
	{
		int val=n*n;
		return val;
	}
	static int cube(int n)
	{
		int cu=n*n*n;
		return cu;
	}
	public static void main(String[] args)
	{
		for(int i=0;i<=5;i++)
		{
			System.out.println(i+"square is:"+square(i)+"cube is:"+cube(i));
		}
	}
}