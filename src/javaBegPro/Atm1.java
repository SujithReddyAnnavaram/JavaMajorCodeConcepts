	package javaBegPro;
	import java.util.*;
	public class Atm1 {
		int pin=2356;
	public void readInput() throws InvalidWithdraw{
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter card pin");
		InvalidWithdraw iw=new InvalidWithdraw();
		if(pin!=sc.nextInt()) {
			System.out.println("Entered pin is denied");
			throw iw ;
		}
		else {
			System.out.println("Entered pin is accessed withdraw money");
		}
	
	}
	}
