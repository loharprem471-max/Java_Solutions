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
		for(int j=i;j>=1;j--)
		{
			System.out.print(i+" ");
		}
		System.out.println();
	}

         
     input.close();
   }
}