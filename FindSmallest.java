package net.konic.arrays;

public class FindSmallest {
	public static void main(String[] args) {
		int a[]= {45,22,89,10};
		int min=a[1];
		for(int i =0; i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
			
		}
		System.out.println("Minimum element of all : "+min);

	}
}
