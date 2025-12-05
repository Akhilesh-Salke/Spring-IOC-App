package in.ashokit.beans;

public class CreditCard implements IPayment{
	public CreditCard() {
		System.out.println("CreditCard :: Constructor ");
	}
	
	public void pay(double amt) {
		System.out.println("Amount paid by Credit Card :: " + amt);
	}

}
