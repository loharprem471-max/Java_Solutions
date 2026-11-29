class Parent
{
	public Parent()
	{
		System.out.println("I am Parent class Constructor");
	}
}

class Child extends Parent
{
	public Child()
	{
		System.out.println("I am Child class Constructor");
	}
}


class SingleInCanCall 
{
public static void main(String args[])
{
	Child obj=new Child();
}

}
	