package Array_progs;

public class binary_search_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {10,20,25,30,60};
		int f=0;
		int l=a.length-1;int key=60;
		boolean rs=false;
		while(f<=l)
		{
			int mid=(f+l)/2;
			if(key==a[mid])
			{
				rs=true;
				break;
			}
			else if(key>a[mid])
			{
				f=mid+1;
				l=l;
			}
			else if(key<a[mid])
			{
				l=mid-1;
				f=f;
			}
				
		}
		if(rs)
		{
			System.out.println("present");
		}
		else
		{
			System.out.println("not present");
		}

	}

}
