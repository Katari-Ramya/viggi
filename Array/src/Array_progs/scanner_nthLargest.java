package Array_progs;
import java.util.Scanner;

public class scanner_nthLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter user input number:");
		int a[] = {12,54,10,23,7,6,45,8};
		int n=scanner.nextInt();
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length-1-i;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					
				}
			}
			if(n>0 && n<a.length)
			{
				System.out.println(a[a.length-n]);
			}
			else
			{
				System.out.println("choose the correct one...!!!");
			}
		}

	}

}
