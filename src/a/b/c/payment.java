package a.b.c;

public class payment {
	
	upipayment upi;
 public void dopayment(double amount)
 {
	 upi.Processpayment(amount);
	 System.out.println("Payment Successfuly"+amount);
 }
}
