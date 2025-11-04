package linearserachalgo;

public class Minmum {

	public static void main(String[] args) {
		int  []nums= {18,12,-7,3,14,28};
		int ans=findMin(nums);
		System.out.println("minmum number is"+ans);
	}

	public  static int findMin(int[] arr) {
		// TODO Auto-generated method stub
		if(arr.length==0) {
			//Throw an exception or return a special value if array can't be empty
			return Integer.MAX_VALUE;
		}
		//Start with the first element as potential minmum 
		int minVal=arr[0];
		for(int i=1; i<arr.length;i++) {
			if(arr[i]<minVal) {
				minVal=arr[i];
			}
		}
		
		
		return minVal;
	}
}
