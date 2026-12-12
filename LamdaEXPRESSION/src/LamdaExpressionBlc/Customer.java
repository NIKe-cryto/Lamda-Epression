package LamdaExpressionBlc;

import LamdaExpressionBlc.Customer;

public class Customer {

    public Customer(String name, double salary, int creditScore, int age) {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {

        String name = IO.readln("Enter Customer Name:");

        
        double salary = Double.parseDouble(IO.readln("Enter Salary:").trim());

       
        int creditScore = Integer.parseInt(IO.readln("Enter Credit Score:").trim());

     
        int age = Integer.parseInt(IO.readln("Enter Age:").trim());

        Customer c = new Customer(name, salary, creditScore, age);

        if (c.checkLoanEligibility()) {
            IO.println(c.name() + " is Eligible for Loan...");
        } else {
            IO.println(c.name() + " is NOT Eligible for Loan...");
        }
    }

	private String name() {
		
		return null;
	}

	private boolean checkLoanEligibility() {
		
		
		return false;
	}
}