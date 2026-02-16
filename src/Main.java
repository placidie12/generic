public class Main {
    public static void main(String[] args) {

        pair<String, Integer> pair1 = new pair<>("Age", 25);
        pair<Integer, String> pair2 = new pair<>(404, "Not Found");


        System.out.println("Pair 1: " + pair1);
        System.out.println("Pair 2: " + pair2);


        pair<String, Double> pair3 = pair.create("Price", 19.99);
        System.out.println("Pair 3: " + pair3);


        pair<String, Integer> pair4 = new pair<>("Age", 25);
        System.out.println("Pair 1 equals Pair 4: " + pair1.equals(pair4)); // true
    }
}
