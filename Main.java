//public class Main {
    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("           IDENTITAS MAHASISWA           ");
        System.out.println("=========================================");
        System.out.println("Nama    : Afimarsiemo Abdhira Mahdi");
        System.out.println("NIM     : 255150707111002");
        System.out.println("Kelas   : TI-A");
        System.out.println("=========================================");

        Invoice[] invoices = {
            new Invoice("Beras", 2, 50000),
            new Invoice("Minyak", 1, 20000),
            new Invoice("Gula", 3, 15000)
        };

        Employee emp = new Employee(101, "Budi", 3000000, invoices);

        Payable payableRef = emp;

        emp.displayInfo();

        System.out.println("\nTotal Gaji Bersih (via polymorphism): " 
                + payableRef.getPayableAmount());
    }