package javaBegPro;
import java.util.*;
public class Voting1 {
 
	public void input() throws ValidVoteException{
		
		ValidVoteException vve=new ValidVoteException();
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your age to vote : ");
		
		int m=sc.nextInt();
		
		if(m>=18 && m<60) {
			System.out.println("You are eligible to vote");
			
		}else {
			System.out.println("You are not Eligible to vote");
			
			throw vve;
		
		}
		
		
	}
}
