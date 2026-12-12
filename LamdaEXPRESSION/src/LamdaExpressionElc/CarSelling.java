
package LamdaExpressionElc;

import java.util.function.Predicate;
import LamdaExpressionBlc.Car;

public class CarSelling {

    public static void main(String[] args) {

        
        String brand = IO.readln(("Enter Brand:"));

       
        double price = Double.parseDouble(IO.readln("Enter Price:").trim());

     
        int mileage = Integer.parseInt(IO.readln("Enter Mileage:").trim());

        Car c = new Car(brand, price, mileage);

        Predicate<Car> isEligible = car ->
                car.price() <= 500000 &&
                car.mileage() >= 20;

        if (isEligible.test(c)) {
            IO.println("Car is eligible for sale.");
        } else {
            IO.println("Car is not eligible for sale.");
        }
    }
}
