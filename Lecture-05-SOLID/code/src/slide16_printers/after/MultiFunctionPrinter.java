package slide16_printers.after;

class MultiFunctionPrinter implements Printer, Scanner, Fax {
    @Override
    public void print(Doc d) {
        System.out.println("Printing " + d.getName());
    }

    @Override
    public void scan(Doc d) {
        System.out.println("Scanning " + d.getName());
    }

    @Override
    public void fax(Doc d) {
        System.out.println("Faxing " + d.getName());
    }
}
