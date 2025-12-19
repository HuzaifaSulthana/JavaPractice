package net.konic.arrays;

public class FindLargest {
	public static void main(String[] args) {
		int a[]= {45,22,89,10};
		int max=a[1];
		for(int i =0; i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			
		}
		System.out.println("Maximum element of all : "+max);
	}

}
