class Cons 
{

	public Cons(int a,int b)
	{
		System.out.println("a+b="+(a+b));
	}
	
	public Cons(int a,int b,int c)
	{
		System.out.println("a+b="+(a+b));
	}
	public Cons(int a,float b)
	{
		System.out.println("a+b="+(a+b));
	}
	public Cons(String a,String b)
	{
		System.out.println(a+b);
	}
}


class ConsOverloading
{
public static void main(String args[])
{
	Cons obj1=new Cons(10,20);
	Cons obj2=new Cons(10,20,30);
	Cons obj3=new Cons(10,11.05f);
	Cons obj4=new Cons("Java ","is OOP lang");

}

}
	