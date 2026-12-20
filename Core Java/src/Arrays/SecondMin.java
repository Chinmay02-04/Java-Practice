package Arrays;

public class SecondMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,5,14,15};
		int min=a[0],smin=a[1];
		for(int i=1;i<a.length;i++) {
			if(a[i]<min) {
				smin=min;
				min=a[i];
			}
			else if(a[i]>min && a[i]<smin) {
				smin=a[i];
			}
		}
		System.out.println(min);
		System.out.println(smin);
	}
	}

