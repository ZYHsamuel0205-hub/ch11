// An object is a bundle of instance variables stored in memory.
// Each object has its own values for its instance variables.
// A reference variable is like a label that points to an object,
// allowing us to access its data through methods.
// Multiple reference variables can refer to the same object.
// A class defines what instance variables every object will have and what methods can be called on it.

// A method can only have ONE return type!!!

public class Temperature {
    
    private double celsius;
    
    public Temperature (double celsius) {
        this.celsius = celsius;
    }
    
    public double getCelsius() {
        return celsius;
    }
    
    public double getFahrenheit() {
        return celsius * 9.0 / 5 + 32;
    }
    
    public static Temperature fromFahrenheit (double fahrenheit) {
       //A static method cannot directly access the instance variable celsius!!!
        //so declare a local variable
        double celsius = (fahrenheit - 32.0) * 5 / 9;
        //celsius is a double
        //but return type is Temperature
        //so create an object using that calculated value
        Temperature result = new Temperature(celsius);
        return result;
    }
    
    public boolean isFreezing() {
        if (celsius <= 0) {
            return true;
        } else {
            return false;
        }
    }
    
    public boolean warmerThan(Temperature t) {
        if (getCelsius() > t.getCelsius()) {
            return true;
        } else {
            return false;
        }
    }
    
    public void warm(double degrees) {
        celsius += degrees;
    }
    
    public boolean equals(Temperature t) {
        if (celsius == t.celsius) {
            return true;
        } else {
            return false;
        }
    }
    
    public String toString() {
        return celsius + " C";
    }
}

/*reflection
Since fromFahrenheit() is called on the class name
and returns a Temperature object, its header must be
public static Temperature fromFahrenheit(double fahrenheit).

I chose celsius as my only instance variable because
Fahrenheit can be calculated directly from Celsius.
Storing both is unnecessary
and could lead to inconsistent values if one is updated but the other is not.

*/
