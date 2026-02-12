package Array_progs;

public class linear_search_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a [] = {10,20,25,30,60,15};
		int key=150;
		boolean rs=false;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==key)
			{
				rs=true;
				break;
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
