package net.konic.arrays;

public class CountEvenOdd {
	public static void main(String[] args) {
		
		int a[]= new int[6];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		a[5]=6;
		int even=0;
		int odd=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				even+=1;
			}else {
				odd+=1;
			}
		}
		System.out.println("num of even numbers: "+even);
		System.out.println("num of odd numbers: "+odd);
	}

}
