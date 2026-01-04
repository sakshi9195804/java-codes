public class B
{
	
	public B(int i,String str)
	{
	   System.out.println("para.constructor");
	}
	public B(String str,double d)
	{
	    System.out.println("string constructor");
	}
	public B(float f,short s)
	{
	    System.out.println("non-para constructors");
	}
	public B()
	{
	    System.out.println("hello");
	}
public static void main(String args[])
{
	System.out.println("main start");
		B b=new B(10,"ABC");
		B b1=new B("sab",123.245);
		B b2=new B(0.03f,10);
		B b3=new B();
	System.out.println("main end");
	}
}
