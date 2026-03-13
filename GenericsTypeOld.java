public class GenericsTypeOld {

    //variabel t tipenya object
    //bisa menyimpan berbagai jenis data
    private Object t;

    //method untuk mengambil nilai dari var t
    public Object get() {
        return t;
    }

    //method untuk menyimpan nilai ke var t
    public void set(Object t) {
        this.t = t;
    }

    public static void main(String args[]) {

        //membuat objek dari class GenericsTypeOld
        GenericsTypeOld type = new GenericsTypeOld();

        //menyimpan data String "Java" ke var t
        type.set("Java");

        //mengambil nilai dari method get()
        //karena tipe return Object, harus casting ke String
        String str = (String) type.get(); // type casting, error prone and can cause ClassCastException
        System.out.println("Data dari object: "+str);
    }
}
