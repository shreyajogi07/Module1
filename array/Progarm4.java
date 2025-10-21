class Progarm4
{
	public static void main(String[] args)
	{
		String str="karnataka";
		System.out.println(str.indexOf('n'));
		System.out.println(str.indexOf('t'));
		System.out.println(str.indexOf('k'));
		int p=str.indexOf(str.indexOf('a'));
		int q=str.indexOf('a',p+1);
		
	}
}