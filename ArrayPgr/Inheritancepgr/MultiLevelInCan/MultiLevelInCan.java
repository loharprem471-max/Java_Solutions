class GrandParent
{
	public GrandParent()
	{
		System.out.println("I am Grand Parent class Constructor ");
	}
}

class Parent 
{
	public Parent()
	{
		System.out.println("I am Parent class Constructor");
	}
}

class Child 
{
	public Child()
	{
		System.out.println("-------------------------------");
		Parent p=new Parent();
		System.out.println("-------------------------------");
		GrandParent gp=new GrandParent();
		System.out.println("I am Child class Constructor");
	}
}


class MultiLevelInCan 
{
public static void main(String args[])
{
	Child obj=new Child();
}

}
	