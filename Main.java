//Interface generic untuk mencari nilai maksimum
// T harus mengimplementasikan Comparable supaya bisa dibandingkan
interface MinMax<T extends Comparable<T>> {
    T max(); //method untuk mencari nilai terbesar
}

// Class generic yang mengimplementasikan interface MinMax
class MyClass<T extends Comparable<T>> implements MinMax<T> {
    T[] vals; //array buat simpan nilai

    //constructor utk menerima array
    MyClass(T[] o) {
        vals = o;
    }

    // method untuk mencari nilai terbesar dalam array
    public T max() {

        // ambil nilai pertama sebagai nilai terbesar sementara
        T v = vals[0];
        
        // looping buat membandingkan dgn elemen lain
        for (int i = 1; i < vals.length; i++) {

            // Menggunakan method compareTo dari interface Comparable
            // jika vals[i] lebih besar dari v
            if (vals[i].compareTo(v) > 0) {

                // maka nilai terbesar diganti
                v = vals[i];
            }
        }
        return v; //return nilai max
    }
}

public class Main {
    public static void main(String[] args) {
        Integer[] inums = {3, 6, 2, 8, 6};
        Character[] chs = {'b', 'r', 'p', 'w'};

        MyClass<Integer> a = new MyClass<>(inums);
        MyClass<Character> b = new MyClass<>(chs);

        System.out.println("Nilai Integer Terbesar: " + a.max());
        System.out.println("Karakter Terbesar: " + b.max());
    }
}
