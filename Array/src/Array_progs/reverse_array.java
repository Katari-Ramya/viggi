package Array_progs;

public class reverse_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,5,7,19,81,64};
		int b[]=new int[a.length];
		int j=0;
		for(int i=a.length-1;i>=0;i--)
		{
			b[j]=a[i];
			j++;
		}
		for(int k=0;k<b.length;k++)
		{
			System.out.println(b[k]);
		}
		

	}

}
