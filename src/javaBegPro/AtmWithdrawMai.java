package javaBegPro;

public class AtmWithdrawMai {

	public static void main(String[] args) {
		Atm2 atm2=new Atm2();
		
		try {
		atm2.withdraw();
		}catch(InvalidWithdraw e) {
			
			try {
			atm2.withdraw();
			}catch(InvalidWithdraw w) {
				try {
					atm2.withdraw();
				}catch(InvalidWithdraw q) {
					System.out.println("Atm card is blocked!!!!   Please reach out to bank");
				}
			}

			
		}

	}

}
