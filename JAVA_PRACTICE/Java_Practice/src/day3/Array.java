package day3;

public class Array {
	public static void main(String[] args) {
		int arr[]=new int[4];
		
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		
		int arr2[]= {50,60,70,80};
		
		for(int i = 0 ; i <= arr.length-1 ; i++) 
			System.out.print(arr[i]+" ");
		System.out.println();
		
		for(int num:arr)
			System.out.print(num+" ");
		
	}
}
