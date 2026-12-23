package test.MethodChaining2;

public class Execution {

    public static void main(String[] args) {

        //Method chaining

        Inter_C a = new Test();

        a.close().open().window();

        String d = a.close().open().door();






    }
}
