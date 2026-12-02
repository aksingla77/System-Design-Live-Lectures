package slide16_printers.after;

class OldPrinter implements Printer {
    @Override
    public void print(Doc d) {
        System.out.println("Old printer printing " + d.getName());
    }
}
