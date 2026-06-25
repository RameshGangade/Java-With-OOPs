// Constructor Exp
class A{

    public A(){

        // this(25);
        System.out.println("Parent Class default Con");

    }
    public A(int age){

        System.out.println("Parent Class Parameterized Con :"+age);

    }
}
class B extends A{

    public B(){


        // super(25);
        System.out.println("Child Class default Con : ");

    }

    public B(int age){

        this();
        System.out.println("Child Class Parameterized con : "+age);

    }
    public void data(){

        System.out.println("Hello");

    }

}
public class Practice2 {


    public static void main(String ar[]){

        B c1=new B(22);
        c1.data();

    }
}
