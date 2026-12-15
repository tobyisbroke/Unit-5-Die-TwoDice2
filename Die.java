import java.util.Random;

public class Die {

    private static final Random generator = new Random();
    private static final int SIDES = 6;

    private int value;

    public Die() {
        roll();
    }

    public void roll() {
        value = generator.nextInt(SIDES) + 1;
    }

    public int getValue() {
        return value;
    }
}