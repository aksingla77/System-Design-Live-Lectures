package slide13_documents.before;

class Document {
    protected String text = "";
    protected String onDisk = "";

    void type(String more) {
        text += more;
    }

    void save() {                   // promise: what you typed is written to disk
        onDisk = text;
        System.out.println("  writing to disk...");
    }

    String onDisk() {
        return onDisk;
    }
}
