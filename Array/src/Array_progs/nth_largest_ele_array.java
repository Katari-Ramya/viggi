package Array_progs;
import java.util.Arrays;

public class nth_largest_ele_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {15,21,30,5,29,13,9,1,7,20};
		int n=4;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
		System.out.println(a[a.length-n]);

	}

}
