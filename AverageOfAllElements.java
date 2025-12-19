package net.konic.arrays;

public class AverageOfAllElements {
	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		int sum=0;
		int avg=0;
		for(int i =0;i<a.length;i++) {
			sum=sum+a[i];
		}
		avg=sum/(a.length);
		System.out.println("Average of all elements: "+avg);
				
				
		
	}

}
