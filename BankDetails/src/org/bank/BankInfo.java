package org.bank;

public class BankInfo extends AxisBank{
//method overriding
	private void saving() {
		System.out.println("savings---10%");

	}
	private void fixed() {
		System.out.println("fixed----3%");
	}
	@Override
	public void deposit() {
	System.out.println("deposit---4%");
	super.deposit();
	}
	
	public static void main(String[] args) {
		BankInfo b=new BankInfo();
		b.saving();
		b.fixed();
		b.deposit();
	}
}