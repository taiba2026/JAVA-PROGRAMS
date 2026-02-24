class w1q5{
	public static void main(String[] args) {

        int num = 9;   // Change this value for different test cases

        int absoluteValue = Math.abs(num);
        double squareRoot = Math.sqrt(Math.abs(num));
        double powerValue = Math.pow(num, 2);
        double sineValue = Math.sin(num);
        double cosineValue = Math.cos(num);

        System.out.println("Absolute value: " + absoluteValue);
        System.out.println("Square root: " + squareRoot);
        System.out.println("Power (num^2): " + (int) powerValue);
        System.out.println("Sine value: " + sineValue);
        System.out.println("Cosine value: " + cosineValue);
    }
}