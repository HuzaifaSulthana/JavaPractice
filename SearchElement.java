package net.konic.arrays;

import java.util.Scanner;

public class SearchElement {
	public static void main(String[] args) {
		
		int a[]= {5,10,15,20};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int x=sc.nextInt();
		for(int i = 0; i<a.length;i++) {
			if(a[i]==x) {
				System.out.println("Given Element is Present");
				break;
			}else {
				System.out.println("Element not present");
				break;
			}
		}
	}

}
