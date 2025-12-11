class a3 {
    public void demo1() {
        System.out.println("Grandparent");
    }
    }

    class B3 extends a3 {
        public void demo2() {
            System.out.println("Parent");
        }
    }

    class c extends B3 {
        public void demo3() {
            System.out.println("Child");
        }
    }
    public class Multiplelevelinheritance {
        public static void main(String[] args) {
            c obj = new c();
            obj.demo1();
            obj.demo2();
            obj.demo3();
        }
    }

