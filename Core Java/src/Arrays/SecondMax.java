package Arrays;

public class SecondMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {16,7,4,9,1};
		int max=a[0],smax=a[1];
		for(int i=1;i<a.length;i++) {
			if(a[i]>max) {
				smax=max;
				max=a[i];
			}
			else if(a[i]<max && a[i]>smax) {	//this else is for if there is a max element at first - this will work ,if there was only if it will not satisfy.
				smax=a[i];
			}
		}
		System.out.println(max);
		System.out.println(smax);
	}

}
