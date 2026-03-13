import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;

/**
 * Wildcard Arguments With An Unknown Type
 * @author javaguides.net
 **/
// contoh penggunaan generic wildcard
public class WildCardSimpleExample {

    // method dengan wildcard (?)
    // bisa menerima collection dgn tipe data apa saja
    public static void printCollection(Collection<?> c) {

        //melakukan perulangan utk menampilkan isi collection
        for (Object e : c) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        // membuat collection menggunakan Arraylist
        Collection<String> collection = new ArrayList<>();
        collection.add("ArrayList Collection");
        printCollection(collection);

        // membuat collection menggunakan LinkedList
        Collection<String> collection2 = new LinkedList<>();
        collection2.add("LinkedList Collection");
        printCollection(collection2);

        // membuat collection menggunakan HashSet
        Collection<String> collection3 = new HashSet<>();
        collection3.add("HashSet Collection");
        printCollection(collection3);
    }
}