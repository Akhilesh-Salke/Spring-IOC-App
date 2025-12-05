package in.ashokit.beans;

public class ShopingCart {
	private IPayment payment;

	public ShopingCart() {
		System.out.println("Shoping Cart :: Constructor");		
	}
	

	public ShopingCart(IPayment payment) {
		this.payment = payment;
		System.out.println("Shoping Cart :: Constructor");
	}
	
	public void doPay(int amt) {
		payment.pay(amt);
	}
}
