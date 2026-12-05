class Cons 
{
String msg;


	public Cons(String msg)
	{
		this.msg=msg;
	}
	
	public Cons(Cons s)
	{
		System.out.println("this is the "+s.msg);
	}
}


class CopyCons
{
public static void main(String args[])
{
	Cons obj=new Cons("Copy Constructor");

	Cons copyobj=new Cons(obj);



}

}
	