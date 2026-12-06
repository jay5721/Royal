interface A {
    int a = 12;                 
    String name = "Dev";        
    void MethodOfA();        

    public static class name {

        public name() {
        }
    }
}


interface B {
    int b = 98;                 
    String str = "CORONA";      

    void MethodOfB();           
}

class C implements A, B {

    public void MethodOfA() {
        System.out.println("A : " + a);
        System.out.println("Name : " + name);
    }


    public void MethodOfB() {
        System.out.println("B : " + b);
        System.out.println("String str : " + str);
    }


    void displayData() {
        MethodOfA();
        MethodOfB();
    }
}


public class multipleInheritance {
    public static void main(String[] args) {
        C c = new C();           
        c.displayData();         
    }
}
