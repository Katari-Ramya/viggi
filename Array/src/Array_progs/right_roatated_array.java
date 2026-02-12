package Array_progs;

public class right_roatated_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {10,20,30,40,50};
		int k=2;
		int ele=a[a.length-1];
		for(int i=a.length-1;i>0;i--)
		{
		 a[i]=a[i-1];	
		}
		a[0]=ele;
		for(int j=0;j<a.length;j++)
		{
			System.out.println(a[j]);
		}

	}

}
