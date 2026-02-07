package javaBegPro;

public class Voting2 {
	
	public void voteSystem()  {
		
		
		Voting1 vt1=new Voting1();
		
		try {
			vt1.input();
			}catch(ValidVoteException e) {
				System.out.println("    ");
System.out.println("2nd chance :- ");
try {
	vt1.input();
}catch(ValidVoteException r) {
	System.out.println("    ");

System.out.println("3rd chance :- ");
try {
	vt1.input();
}catch(ValidVoteException y) {
	System.out.println("Max Chances Reached App Terminated");
						}
					}
			}
	       

		
	}
}
