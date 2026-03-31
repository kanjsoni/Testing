import java.util.Scanner ;
public class T {
	
	public static void main(String[] args) {
		// Write your code here
	Scanner in = new Scanner(System.in);
	System.out.println("Enter Any No.");
		int n = in.nextInt();
		int digit , sum =0, oddSum= 0;
		int num = n;
		while(num != 0){
			digit= num%10;
			if(digit %2 ==0){
				sum += digit;
			}else{
				oddSum += digit;
			}
			num = num/10;
		}
		System.out.println(oddSum +"Odd" + sum+ "even");
	
	}
}
