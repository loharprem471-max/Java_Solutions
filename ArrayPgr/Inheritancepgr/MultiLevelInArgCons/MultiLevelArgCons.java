class GrandParent
{
	public GrandParent(int a)
	{
		System.out.println("Grand Parent Value :"+a);
	}
}

class Parent extends GrandParent
{
	public Parent(int a,int b)
	{
		super(a);
		System.out.println("Parent class value :"+b);
	}
}

class Child extends Parent
{
	public Child(int a,int b,int c)
	{
		super(a,b);
		System.out.println("Child class Value :"+c);
	}
}


class MultiLevelArgCons
{
public static void main(String args[])
{
	Child obj=new Child(10,20,30);
}

}
	