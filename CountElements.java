package net.konic.arrays;

import java.util.Scanner;

public class CountElements {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[]= {2,3,2,4,2};
		
		int element=0;

		System.out.println("Enter Number: ");
		int num=sc.nextInt();
		for(int i=0;i<a.length;i++) {
			if(a[i]==num) {
				element+=1;
			}
		}
		System.out.println("Number of Elements Present :"+element);
	}

}
