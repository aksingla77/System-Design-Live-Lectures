package slide16_printers.after;

public class Main {
    static void printAll(Printer[] printers, Doc d) {
        for (Printer p : printers) {
            p.print(d);             // any printer works
        }
    }

    static void scanAll(Scanner[] scanners, Doc d) {
        for (Scanner s : scanners) {
            s.scan(d);
        }
    }

    public static void main(String[] args) {
        Doc slip = new Doc("salary-slip.pdf");
        printAll(new Printer[] { new MultiFunctionPrinter(), new OldPrinter() }, slip);
        scanAll(new Scanner[] { new MultiFunctionPrinter() }, slip);
        // new Scanner[] { new OldPrinter() } does not compile
    }
}
