package test.MethodChaining1;

public class Execution {

    public static void main(String[] args) {

        //method chaining
        Gyama x = new Gyama();

        x.set().demo().test();

        System.out.println("==============");

        int a = x.set().demo().get();
        Alpha c = x.set().demo();

//if in method chaining in alpha class method void then at time
//..execution object creation & not use int,char,string

    }
}
