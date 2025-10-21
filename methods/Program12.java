class Program12
{
	static char play()
	{
		return 'j';
	}
	static boolean send()
	{
		return false;
	}
	public static void main(String[] args)
	{
		boolean bool=send();
		System.out.println("returnrd value :"+bool);
		
		System.out.println("returned value:" +play());
	}
}