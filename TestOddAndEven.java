class OddAndEven {
    int oddcount;
    int evencount;
    int num[];

    OddAndEven(int num[]) {
        this.num = num;
    }

    public void oddevencount() {
        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                evencount += 1;
            } else
                oddcount += 1;
        }
        System.out.println("odd count: " + oddcount);
        System.out.println("even count: " + evencount);
    }
}

public class TestOddAndEven {
    public static void main(String[] args) {
        OddAndEven s1 = new OddAndEven(new int[] {2, 3, 4, 5, 6, 7, 10,12,14,18});
        s1.oddevencount();
    }
}
