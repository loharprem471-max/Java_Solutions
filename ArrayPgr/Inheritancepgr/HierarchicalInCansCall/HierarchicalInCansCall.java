class Parent
{
	public Parent()
	{
		System.out.println("I am Parent class Constructor");
	}
}

class Child1 extends Parent
{
	public Child1()
	{
		System.out.println("I am Child1 class Constructor");
	}
}



class Child2 extends Parent
{
	public Child2()
	{
		System.out.println("I am Child2 class Constructor");
	}
}

class HierarchicalInCansCall 
{
public static void main(String args[])
{
	Child1 obj1=new Child1();
System.out.println("--------------------------------------");
	Child2 obj2=new Child2();
}

}
	