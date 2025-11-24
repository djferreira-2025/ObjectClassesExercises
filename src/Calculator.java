public class Calculator {
    private double value;
    private double lastValue;

    Calculator() {
        value = 0.0;
    }

    double getValue() {
        return value;
    }
    void print() {
        IO.println("| " + value + " |");
    }

    void subtract(double amount) {
        save();
        value -= amount;
    }

    void add(double amount) {
        save();
        value += amount;
    }

    void divide(double divisor) {
        save();
        value /= divisor;
    }

    void multiply(double multiplier) {
        save();
        value *= multiplier;
    }

    void zeroize() {
        save();
        value = 0.0;
    }

    void undo() {
        value = lastValue;
    }

    void save() {
        lastValue = value;
    }
}
