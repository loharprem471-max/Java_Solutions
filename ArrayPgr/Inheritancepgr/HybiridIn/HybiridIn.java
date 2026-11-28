interface GrandParent
{
	public void displayGParent();
}


interface Parent2 extends GrandParent
{
	public void displayParent2();
}

class Parent1	
{
	public void displayParent1()
	{
		System.out.println("I am Parent1 class");
	}
}

class Child extends Parent1 implements Parent2
{

	public void displayGParent()
	{
		System.out.println("I am GrandParent class(interface");
	}

	
	public void displayParent2()
	{
		System.out.println("I am Parent2 class(interface) ");

	}

	public void displayChild()
	{
		System.out.println("I am Child class ");
	}
}


class HybiridIn 
{
public static void main(String args[])
{
	GrandParent obj=new Child();
	obj.displayGParent();
System.out.println("-------------------------------------");
	
	Parent1 p1=new Child();
	p1.displayParent1();

System.out.println("----------------------------------------");

	Parent2 p2=new Child();
	p2.displayParent2();

	Child ch=new Child();
	ch.displayChild();
}

}
	