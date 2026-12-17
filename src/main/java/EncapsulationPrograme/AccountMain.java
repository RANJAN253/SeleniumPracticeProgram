package EncapsulationPrograme;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Account acc = new Account();
		acc.setAccno(1001);
		acc.setAmount(5000);
		acc.setName("Ranjan");
		System.out.println(acc.getAccno());
		System.out.println(acc.getAmount());
		System.out.println(acc.getName());
		

	}

}
