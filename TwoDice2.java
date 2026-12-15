public class TwoDice2 {

    public static void main(String[] args) {
        Die first = new Die();
        Die second = new Die();

        System.out.println("The first die is " + first.getValue());
        System.out.println("The second die is " + second.getValue());

        if (first.getValue() == second.getValue()) {
            System.out.println("The dice are the same");
        } else if (first.getValue() > second.getValue()) {
            System.out.println("The first die has a higher value");
        } else {
            System.out.println("The second die has a higher value");
        }
    }
}