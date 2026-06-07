package clinic;

public class bankAccount {
	String accountNumber;
	String Balance;
	static String bankName="State Bank";
	void display() {
		System.out.println("Bankname :"+bankName + " | Account NUmber :"+accountNumber+" | Balance : "+Balance);
	}
	public static void main(String[] args) {
		bankAccount b1=new bankAccount();
		b1.accountNumber="123456";
		b1.Balance="78000";
		b1.display();
		bankAccount b2=new bankAccount();
		b2.accountNumber="789456";
		b2.Balance="20000";
		b2.display();
	}

}
