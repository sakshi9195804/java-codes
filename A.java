public class A
{
	public A()
		{
		  System.out.println("constructor called");
		}
	public static void main(String argss[])
		{
			System.out.println("main Start");
				A a=new A();
				A a1=new A();
			System.out.println("main end");
		}
}