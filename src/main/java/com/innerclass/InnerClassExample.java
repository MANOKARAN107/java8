package com.innerclass;

/**
 * Inner class types and examples
 * Types: Non-static inner class, static nested class, method local class, anonymous class
 */
public class InnerClassExample {

    public String pu = "Public";
    private String pr = "Private";

    static String staticWord = "Hello";
    private final String finalWord = "Final";

    // Non - static inner class
    /**
     * Defined within another class.
     * Can access members (including private members) of the outer class.
     * Needs an instance of the outer class to be instantiated.
     * */
    /*class InnerClass {
        void hello() {
            System.out.println(pr + pu);
        }
    }

    public static void main(String[] args) {
        InnerClass innerClassExample = new InnerClassExample().new InnerClass();
        innerClassExample.hello();
    }*/

    // static inner class
    /**
     * Declared static within the outer class.
     * Cannot access non-static members of the outer class directly (since it does not have an implicit reference to the outer class).
     * Can be instantiated without needing an instance of the outer class.
     * */
    /*static class InnerClass {
        void hello() {
            System.out.println(staticWord);
        }
    }

    public static void main(String[] args) {
        InnerClass nested = new InnerClassExample.InnerClass();
        nested.hello();
    }*/

    // Method Local class
    /**
     * Defined within a method of an outer class.
     * Only accessible within the method where it is defined.
     * Can access final or effectively final variables of the enclosing method.
     */
    /*void methodLocal() {

        class MethodLocalClass {
            void display() {
                System.out.println(staticWord + finalWord);
            }
        }

        MethodLocalClass methodLocalClass = new MethodLocalClass();
        methodLocalClass.display();
    }

    public static void main(String[] args) {
        InnerClassExample innerClassExample = new InnerClassExample();
        innerClassExample.methodLocal();
    }*/


    // Anonymous class
    /**
     * A special type of inner class without a name.
     * Typically used for implementing interfaces or extending classes on the fly, particularly for single-use implementations.
     * Defined and instantiated in a single statement.
     * */
    interface Greet {
        void sayHello();
    }

    /*public static void main(String[] args) {
        Greet greeting = new Greet() {  // Anonymous inner class implementing Greet
            @Override
            public void sayHello() {
                System.out.println("Hello from an anonymous inner class");
            }
        };
        greeting.sayHello();
    }*/
}
