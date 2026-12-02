package slide13_documents.after;

class TextDocument extends Document implements Editable {
    private String onDisk = "";

    @Override
    public void type(String more) {
        text += more;
    }

    @Override
    public void save() {
        onDisk = text;
        System.out.println("  writing to disk...");
    }

    String onDisk() {
        return onDisk;
    }
}
