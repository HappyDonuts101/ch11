public class Temperature {

    //instance variables
    private double celsius;

    public Temperature(double amount) {
        this.celsius = amount;
    }

    public double getFarenheit() {
        return celsius * 9/5 + 32;
    }

    public double getCelsius() {
        return celsius;
    }

    public boolean isFreezing() {

        if(celsius<=0) return true;
        return false;

    }

  public static Temperature fromFarenheit(double f) {

    double c = (f-32) * 5/9;
    return new Temperature(c);
  }


  public boolean warmerThan(Temperature other) {

    if(this.celsius> other.celsius) return true;
    return false;

  }

  public boolean equals(Temperature other) {
    final double DELTA = 0.001;
    return Math.abs(this.celsius - other.celsius) < DELTA;
}

public void warm(double amount) {
    celsius = celsius + amount;


}
public String toString() {
    return celsius + " C";
}




}
