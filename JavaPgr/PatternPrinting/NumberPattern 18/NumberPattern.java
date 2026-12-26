import java.util.Scanner;

class NumberPattern
{
  public static void main(String args[])
  {
	int range=0;
     	Scanner input=new Scanner(System.in);

     	System.out.println("Enter a Range :");
    	 range=input.nextInt();

	System.out.println("Pattern Printting ");



	for(int i=range;i>=1;i--)
	{
		for(int j=range;j>=i;j--)
		{
			System.out.print(j+" ");
		}
		System.out.println();
	}



	for(int i=1;i<=range;i++)
	{
		for(int j=range;j>=i;j--)
		{
			System.out.print(j+" ");
		}
		System.out.println();
	}


         
     input.close();
   }
}