
package LamdaExpressionElc;

import java.util.function.Predicate;

public class OddEvenLamdaByExpression {

    public static void main(String[] args) {

        Predicate<Integer> isEven = num -> num % 2 == 0;

        Predicate<Integer> isGreaterThan = num -> num > 10;

        Predicate<Integer> isPrime = num -> {

            if (num <= 1) {
                return false;
            }

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    return false;
                }
            }

            return true;
        };

        IO.println("Enter your Number:");
        int num = Integer.parseInt(IO.readln().trim());

        IO.println(num + " is even: " +
                CalculateLogic.testPredicate(num, isEven));

        IO.println(num + " is greater than 10: " +
                CalculateLogic.testPredicate(num, isGreaterThan));

        IO.println(num + " is prime: " +
                CalculateLogic.testPredicate(num, isPrime));
    }
}

class CalculateLogic {

    public static boolean testPredicate(int num, Predicate<Integer> p) {
        return p.test(num);
    }
}
