class w1q4{
	public static void main(String[] args) {

        double num = 3.7;   // Change this value for different test cases

        double numRound = Math.round(num);
        double numCeil = Math.ceil(num);
        double numFloor = Math.floor(num);
        int numInteger = (int) num;

        System.out.println("numRound: " + numRound);
        System.out.println("numCeil: " + numCeil);
        System.out.println("numFloor: " + numFloor);
        System.out.println("numInteger: " + numInteger);
    }
}