public class Burung extends Hewan {

    @Override
    public void bersuara() {
        System.out.println("Burung berkicau");
    }

    @Override
    public void makan() {
        System.out.println("Burung memakan biji-bijian");
    }

    public void terbang() {
        System.out.println("Burung sedang terbang di udara");
    }

    public void membuatSarang() {
        System.out.println("Burung sedang membuat sarang");
    }
}