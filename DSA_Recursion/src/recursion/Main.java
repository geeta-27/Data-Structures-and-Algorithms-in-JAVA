package recursion;

public class Main {
	public static void main(String[] args) {
//		walk(5);
		
//		System.out.println(factorial(8));
		
		System.out.println(power(8,9));
	}

	
	//Iteration
	
//	private static void walk(int steps) {
//		
//		for(int i=0;i<steps;i++)
//		{
//			System.out.println("You take a step!");
//		}
	
	//Recursion

//	private static void walk(int steps) {
//		if(steps<1) return;
//		System.out.println("You take a step!");
//		walk(steps-1);
//	}
	
	
//	private static int factorial(int num) {
//		if(num<1) return 1;
//		return num*factorial(num-1);
//	}
	

	private static int power(int base, int expo) {
		if(expo<=1) return 1;
		return base*power(base, expo-1);
	}
}
