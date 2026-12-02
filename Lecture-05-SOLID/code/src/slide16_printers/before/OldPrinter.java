package slide16_printers.before;

// Can only print, but the interface forces scan() and fax()
class OldPrinter implements Machine {
    @Override
    public void print(Doc d) {
        System.out.println("Old printer printing " + d.getName());
    }

    @Override
    public void scan(Doc d) {
        throw new UnsupportedOperationException("OldPrinter can't scan");
    }

    @Override
    public void fax(Doc d) {
        throw new UnsupportedOperationException("OldPrinter can't fax");
    }
}
