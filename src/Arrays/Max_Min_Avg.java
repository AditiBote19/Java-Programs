package Arrays;

public class Max_Min_Avg {

	public static void main(String[] args) {
		int []arr= {1,2,3,4,5,6};
		int avg=0;
		int max=0;
		int min=arr[0];
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		avg=sum/arr.length+1;
		System.out.println(avg);
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<arr[0]) {
				min=arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);

	}

}
