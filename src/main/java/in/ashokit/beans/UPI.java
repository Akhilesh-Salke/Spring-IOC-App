package in.ashokit.beans;

public class UPI implements IPayment{
	public UPI() {
		System.out.println("UPI :: Constructor ");
	}
	
	public void pay(double amt) {
		System.out.println("Amount paid by UPI :: " + amt);
	}

}
