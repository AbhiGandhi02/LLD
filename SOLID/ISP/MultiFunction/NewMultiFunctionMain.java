// Before: Fat interface forces BasicPrinter to implement everything
interface MultiFunctionDevice {
    void print(String document);
    void scan(String document);
    void fax(String document, String number);
    void staple(String document);
}

class BasicPrinter implements Printable {
    @Override
    public void print(String document) {
        System.out.println("BasicPrinter -> Printing: " + document);
    }

    
}

class OfficePrinter implements Printable, Scannable, Faxable{
    @Override
    public void print(String document) {
        System.out.println("OfficePrinter -> Printing: " + document);
    }

    @Override
    public void scan(String document){
        System.out.println("OfficePrinter -> Scanning: " + document);
    }

    @Override
    public void fax(String document, String number){
        System.out.println("OfficePrinter -> Faxing: " + document + " to " + number);
    }
}

class FullDevice implements Printable, Scannable, Faxable, Staple{
    @Override
    public void print(String document) {
        System.out.println("FullDevice -> Printing: " + document);
    }

    @Override
    public void scan(String document){
        System.out.println("FullDevice -> Scanning: " + document);
    }

    @Override
    public void fax(String document, String number){
        System.out.println("FullDevice -> Faxing: " + document + " to " + number);
    }

    @Override
    public void staple(String document){
        System.out.println("FullDevice -> Stapling: " + document);
    }
}

interface Printable{
    void print(String document);
}

interface Scannable{
    void scan(String document);
}

interface Faxable{
    void fax(String document, String number);
}

interface Staple{
    void staple(String document);
}

public class NewMultiFunctionMain {
    public static void main(String[] args) {
        BasicPrinter printer = new BasicPrinter();
        printer.print("report.pdf");

        OfficePrinter officePrinter = new OfficePrinter();
        officePrinter.print("memo.pdf");
        officePrinter.scan("memo.pdf");
        officePrinter.fax("memo.pdf", "555-1234");

        FullDevice fullDevice = new FullDevice();
        fullDevice.print("contract.pdf");
        fullDevice.scan("contract.pdf");
        fullDevice.fax("contract.pdf", "555-5678");
        fullDevice.staple("contract.pdf");
    }
}

// TODO: Create Printable, Scannable, Faxable, and Stapleable interfaces.
// TODO: Refactor BasicPrinter to implement only Printable.
// TODO: Create an OfficePrinter that implements Printable, Scannable, and Faxable.
// TODO: Create a FullDevice that implements all four interfaces.