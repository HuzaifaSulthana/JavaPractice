package net.konic.arrays;

public class CopyElements {
	public static void main(String[] args) {
		int a[]= {10,20,30};
		int a1[]=new int[3];
		for(int i=0;i<a.length;i++) {
			a1[i]=a[i];
		}
		System.out.print("Copied Array: ");
		for(int j=0;j<a1.length;j++) {
			System.out.print(a[j]+" ");
			}
		}

}
