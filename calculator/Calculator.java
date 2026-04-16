package PracticeProgram;

import java.util.Scanner;

abstract class value
{
	int a,b,result;
	void setValue(int x,int y)
	{
		a=x;
		b=y;
	}
	int getResult()
	{
		return result;
		
	}
}
class Addition extends value
{
	int getResult()
	{
		return a+b;
	}
}
class Mul extends value
{
	int getResult()
	{
		return a*b;
	}
}
class Substraction extends value
{
	int getResult()
	{
		return a-b;
	}
	
}
public class Calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values of a and b");
		int a=sc.nextInt();
		int b=sc.nextInt();
	Addition ad=new Addition();
	ad.setValue(a, b);
	int res=ad.getResult();
	System.out.println("Addition is "+res);
	Mul ml=new Mul();
	ml.setValue(a, b);
	int res1=ml.getResult();
	System.out.println("Multiplication is "+res1);
	Substraction s=new Substraction();
	s.setValue(a, b);
	int res2=s.getResult();
	System.out.println("Substraction is "+res2);

	}

}
