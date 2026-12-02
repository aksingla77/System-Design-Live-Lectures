package slide16_printers.before;

public class Main {
    static void scanAll(Machine[] machines, Doc d) {
        for (Machine m : machines) {
            m.scan(d);              // the type says every Machine can scan
        }
    }

    public static void main(String[] args) {
        Machine[] office = { new MultiFunctionPrinter(), new OldPrinter() };
        scanAll(office, new Doc("salary-slip.pdf"));    // crashes at OldPrinter: L, way 2
    }
}
