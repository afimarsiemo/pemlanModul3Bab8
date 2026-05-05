interface Colorable {
    void howToColor();
}

interface MyComparable {
    int compareTo(Object obj);
}

class Rectangle implements Colorable, MyComparable {
    private String warna;
    private int kategori;

    public Rectangle() {}

    public Rectangle(String warna) {
        this.warna = warna;
    }

    public void howToColor() {
        if (warna == null) {
            System.out.println("tidak ada warna");
        } else {
            System.out.println("warna: " + warna);
        }
    }

    public int compareTo(Object obj) {
        kategori = (int) obj;

        if (kategori == 0) {
            System.out.println("cat 2.5L");
        } else {
            System.out.println("cat 6.5L");
        }

        return kategori;
    }
}

class Main {
    public static void main(String[] args) {

        System.out.println("=========================================");
         System.out.println("           IDENTITAS MAHASISWA           ");
         System.out.println("=========================================");
         System.out.println("Nama    : Afimarsiemo Abdhira Mahdi");
         System.out.println("NIM     : 255150707111002");
         System.out.println("Kelas   : TI-A");
        System.out.println("=========================================");
        Rectangle r1 = new Rectangle("merah");
        Rectangle r2 = new Rectangle();
        Rectangle r3 = new Rectangle();

        r1.howToColor();
        r2.howToColor();
        r3.compareTo(4);
    }
}