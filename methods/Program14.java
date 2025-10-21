class Program14
{
	static double addition(double a,double b)
	{
		double sum=a+b;
		return sum;
	}
	static double substraction(double c,double d)
	{
		double sub=c-d;
		return sub;
	}
	public static void main(String[] args)
	{
		System.out.println("the sum is:"+addition(10,20));
		System.out.println("the sum is:"+addition(2.3,3.5));
		System.out.println("the sum is:"+addition(12,2.5));
		System.out.println("the sum is:"+addition(3.5,10));
		System.out.println("the sum is:"+substraction(20,10));
		System.out.println("the sum is:"+substraction(3.5,1.5));
	}
}