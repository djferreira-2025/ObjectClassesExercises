public class Counter {
    private int value;
    private int max;

    Counter(int max) {
        this.max = max;
        this.value = 0;
    }

    void increment(){
        if (value + 1 <= max){
            value++;
        } else{
            value = max;
        }
    }

    void increment(int amount) {
        if (value + amount <= max){
            value += value;
        } else {
            value = max;
        }

    }

    void decrement() {
        if (value > 0){
            value--;
        }
    }

    void decrement(int amount) {
        if (value - amount >= 0) {
            value -= amount;
        }
    }

    void print() {
        IO.println(value);
    }
}
