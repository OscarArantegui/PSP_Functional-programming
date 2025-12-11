//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Exercise 1.
        /*
        Given the following functional interface
            interface MyFunctionalInterface {
               void operate(int a, int b);
            }

            Write the necessary code in the following class for:
            Create and execute an implementation of this interface using lambda instructions that given two numbers will print the result of its multiplication.
            Create and execute a second implementation of this interface using lambda instructions that given two numbers will print the result of its addition.

            public class Exercise11 {
                public static void main(String[] args) {

                }
            }


         */
        MyFunctionalInterface multiply = (a , b) -> System.out.println(a +" x " + b + " = " + (a*b));
        MyFunctionalInterface add = (a , b) -> System.out.println(a +" + " + b + " = " + (a+b));

        multiply.operate(4,9);
        add.operate(9,8);

    }
}