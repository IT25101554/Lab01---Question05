public class IT25101554IPPrep2S {

    // Methods
    public int add(int x, int y) {
        return x + y;
    }

    public int multiply(int x, int y) {
        return x * y;
    }

    public int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {

        // Create object of THIS class
        IT25101554IPPrep2S calc = new IT25101554IPPrep2S();

        // First expression: (3*4 + 5*7)^2
        int firstMultiplication = calc.multiply(3, 4);
        int secondMultiplication = calc.multiply(5, 7);
        int firstAddition = calc.add(firstMultiplication, secondMultiplication);
        int firstSquare = calc.square(firstAddition);

        // Second expression: (4+7)^2 + (8+3)^2
        int ftAddition = calc.add(4, 7);
        int ftSquare = calc.square(ftAddition);
        int sdAddition = calc.add(8, 3);
        int sdSquare = calc.square(sdAddition);
        int tdAddition = calc.add(ftSquare, sdSquare);

        // Print results
        System.out.println("Answer of first question: " + firstSquare);
        System.out.println("Answer of second question: " + tdAddition);
    }
}
