public class Main {
    public static void main(String[] args) {

       
        int part1 = Calculator.multiply(3, 4);
        int part2 = Calculator.multiply(5, 7);
        int sum1 = Calculator.add(part1, part2);
        int result1 = Calculator.square(sum1);

        System.out.println("Result of (3 * 4 + 5 * 7)^2 = " + result1);

       
        int sumA = Calculator.add(4, 7);
        int squareA = Calculator.square(sumA);

        int sumB = Calculator.add(8, 3);
        int squareB = Calculator.square(sumB);

        int result2 = Calculator.add(squareA, squareB);

        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}
