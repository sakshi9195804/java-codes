public class B
{
	
	public B(int i)
	{
	   System.out.println("para.constructor");
	}
	public B(String str)
	{
	    System.out.println("string constructor");
	}
	public B()
	{
	    System.out.println("non-para constructors");
	}
public static void main(String args[])
{
	System.out.println("main start");
		B b=new B(10);
		B b1=new B("sab");
		B b2=new B();
		B b3=new B();
	System.out.println("main end");
	}
}
