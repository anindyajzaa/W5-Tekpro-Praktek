// Class generic dengan batasan tipe
// T hanya boleh berupa class A atau turunan dari A
class Bound<T extends A> {

    // variabel utk menyimpan objek
    private T objRef;

    // constructor untuk menerima objek
    public Bound(T obj) {
        this.objRef = obj;
    }

    // method utk menjalankan method displayClass()
    public void doRunTest() {
        this.objRef.displayClass();
    }
}
//Superclass
class A {

    //method utk menampilkan pesan
    public void displayClass() {
        System.out.println("Inside super class A");
    }
}
//Subclass B yang mewarisi class A
class B extends A {

    //override method displayClass()
    public void displayClass() {
        System.out.println("Inside sub class B");
    }
}
// Subclass C yang juga mewarisi class A
class C extends A {

    //override method displayClass()
    public void displayClass() {
        System.out.println("Inside sub class C");
    }
}

public class BoundedClass {

    public static void main(String a[]) {

        // membuat objek Bound dengan tipe C
        Bound<C> bec = new Bound<C>(new C());
        bec.doRunTest();

        // membuat objek Bound dengan tipe B
        Bound<B> beb = new Bound<B>(new B());
        beb.doRunTest();

        // membuat objek Bound dengan tipe A
        Bound<A> bea = new Bound<A>(new A());
        bea.doRunTest();
    }
}