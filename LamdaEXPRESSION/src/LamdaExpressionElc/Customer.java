package LamdaExpressionElc;

import java.util.function.Predicate;

public record Customer(String name, Double salary, Integer creditScore, Integer age) {

    public boolean checkLoanEligibility() {

        Predicate<Customer> p = c ->
                c.salary() > 25000 &&
                c.creditScore() > 700 &&
                c.age() > 21;

        return p.test(this);
    }
}