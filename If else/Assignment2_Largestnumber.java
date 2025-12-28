package day2;

public class Assignment2_Largestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 8;
		int num2 = 6;
		int num3 = 9;
		if (num1>num2 && num2>num3)
		{
			System.out.print("largest number is " + num1);
		}
		else if (num2>num3 && num3>num1)
		{
			System.out.print("largest number is " + num2);
		}
		else
		{
			System.out.print("largest number is " + num3);
		}
		

	}

	

}
