public class Method
{
	public void m1()
	{
		System.out.println("m1 called");
	}
	public void m2()
	{
		System.out.println("m2 called");
	}
	
	public static void main(String args[])
	{
		System.out.println("main start");
		Method obj=new Method();
			obj.m1();
			obj.m2();
		System.out.println("main end");
	}
}