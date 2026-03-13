public class GenericsMethods {

    // Java Generic Method dgn tipe parameter T
    // Digunakan untuk membandingkan dua objek GenericsType
    public static <T> boolean isEqual(GenericsType<T> g1, GenericsType<T> g2) {

        //ngambil nilai dari ke2 objek lalu membandingkannya
        return g1.get().equals(g2.get());
    }

    public static void main(String args[]) {

        //Membuat objek GenericsType dengan tipe String
        GenericsType<String> g1 = new GenericsType<>();
        g1.set("Java"); //menyimpan nilai "Java"

        //objek GenericsType kedua
        GenericsType<String> g2 = new GenericsType<>();
        g2.set("Java");

        //memanggil generic method dgn menyebutkan tipe secara eksplisit
        boolean isEqual = GenericsMethods.<String>isEqual(g1, g2);
        // above statement can be written simply as (bisa juga pake ini)
        isEqual = GenericsMethods.isEqual(g1, g2);

        //Menmapilkan hasil perbandingan
        System.out.println("Apakah kedua nilai sama? " + isEqual);

        /*
         * This feature, known as type inference, allows you to invoke
         * a generic method as an ordinary method, without specifying 
         * a type between angle brackets 
         */
        
        // Compiler will infer the type that is needed
    }
}
