
public class HelloWorld {

	public static int fibo(int n) {
		if(n==1||n==0) {
			return n;
		}
		return fibo(n-1)+fibo(n-2);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(fibo(2)); // n==3
		boolean arr[] = new boolean[501];
		for(int i=2; i<24; i++) { // sqrt(500)
			if(!arr[i]) {
				for(int j=2; j*i<501; j++) {
					arr[j*i]=true;
				}
			}
		}
		for(int i=1; i<500; i++) {
			if(!arr[i]) {
				System.out.println(i);
			}
		}
	}

}
