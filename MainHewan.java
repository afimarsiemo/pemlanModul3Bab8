public class MainHewan {
    public static void main(String[] args) {

        System.out.println("=========================================");         System.out.println("           IDENTITAS MAHASISWA           ");
         System.out.println("=========================================");
         System.out.println("Nama    : Afimarsiemo Abdhira Mahdi");
         System.out.println("NIM     : 255150707111002");
         System.out.println("Kelas   : TI-A");
         System.out.println("=========================================");
        System.out.println("=========================================");
        System.out.println("               Data Hewan");
        System.out.println("=========================================");
        Hewan hewan = new Hewan();
        hewan.makan();
        hewan.berjalan();
        hewan.bersuara();
        System.out.println("=========================================");
        System.out.println("               Data Burung");
        System.out.println("=========================================");
        Burung burung = new Burung();
        burung.makan();
        burung.berjalan();
        burung.bersuara();
        burung.terbang();
        burung.membuatSarang();
    }
}
