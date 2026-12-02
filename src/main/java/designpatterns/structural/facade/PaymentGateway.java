package designpatterns.structural.facade;

public class PaymentGateway {
	private int nextTransactionId = 1;

	public boolean charge(String cardNumber, int amountInRupees) {
		if(cardNumber.endsWith("0000")) {
			System.out.println("Payment: card ending " + lastFour(cardNumber) + " declined");
			return false;
		}
		System.out.println("Payment: charged Rs. " + amountInRupees + " to card ending " + lastFour(cardNumber)
				+ " (txn " + nextTransactionId++ + ")");
		return true;
	}

	private static String lastFour(String cardNumber) {
		return cardNumber.substring(Math.max(0, cardNumber.length() - 4));
	}
}
