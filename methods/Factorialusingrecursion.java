class Factorialusingrecursion
{
	static void findfactorial(int n,int fact)
	{
		fact=fact*n;
		if(n>1)
		{
			n--;
			findfactorial(n,fact);
		}
		else
		{
			System.out.println("factorial is:"+fact);
		}
	}

	public static void main(String[] args)
	{
		findfactorial(5,1);
	}
}