package Array_progs;

public class largest_number_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,5,7,19,81,64};
		int max=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println(max);

	}

}
