public class GenericsType<T> {

    //variabel t menggunakan tipe generic T
    private T t;

    //method untuk mengambil nilai dari variabel t
    public T get() {
        return this.t;
    }

    //method untuk menyimpan nilai ke variabel t
    public void set(T t1) {
        this.t = t1;
    }

    public static void main(String args[]) {

        //membuat objek dengan tipe generic String
        GenericsType<String> type = new GenericsType<>();

        //menyimpan data String
        type.set("Java"); // valid

        //bisa simpan berbagai tipe data
        GenericsType type1 = new GenericsType(); // raw type
        type1.set("Java"); // valid
        type1.set(10); // valid and autoboxing support
        System.out.println(type.get());
        System.out.println(type1.get());
    }
}
