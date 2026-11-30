class GrandParent
{
	public GrandParent()
	{
		System.out.println("I am Grand Parent Constructor ");
	}
}

class Parent extends GrandParent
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


class MultiLevelInCasCall 
{
public static void main(String args[])
{
	Child obj=new Child();
}

}
	