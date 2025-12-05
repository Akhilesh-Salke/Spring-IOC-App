package in.ashokit.beans;

public class DebitCard implements IPayment{
	public DebitCard() {
		System.out.println("DebitCard :: Constructor ");
	}
	
	public void pay(double amt) {
		System.out.println("Amount paid by Debit Card :: " + amt);
	}

}
