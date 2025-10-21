class Progarm5
{
	public static void main(String[] args)
	{
		String str="developer";
		System.out.println(str.lastIndexOf('v'));
		System.out.println(str.lastIndexOf('p'));
		System.out.println(str.lastIndexOf('l'));
		int p=str.lastIndexOf(str.lastIndexOf('e'));
		int q=str.lastIndexOf('e',p-1);
		System.out.println(p);
		System.out.println(q);
	}
}