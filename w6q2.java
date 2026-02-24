interface A {
    void methodA();
}

interface B {
    void methodB();
}

class C implements A, B {

    public void methodA() {
        System.out.println("Method A called");
    }

    public void methodB() {
        System.out.println("Method B called");
    }
}

public class w6q2 {
    public static void main(String[] args) {

        C obj = new C();

        obj.methodA();
        obj.methodB();
    }
}