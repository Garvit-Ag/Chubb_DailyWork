
public class Trial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1002,110,23445,6789,9807,6455,75432};
		for(int i=1; i<arr.length; i++) {
			int temp = arr[i];
			int j;
			for(j=i-1; j>=0; j--) {
				if(arr[j]>arr[j+1]) {
					//shift
					arr[j+1]=arr[j];
				}
				else {
					break;
				}
			}
			arr[j+1]=temp;
		}
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
		// best case O(n)
		//worst case O(n^2)
	}

}
