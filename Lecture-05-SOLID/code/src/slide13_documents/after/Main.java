package slide13_documents.after;

public class Main {
    static void closeEditor(Editable doc) {
        doc.save();
        System.out.println("All changes saved");
    }

    public static void main(String[] args) {
        TextDocument notes = new TextDocument();
        notes.type("Meeting at 5");
        closeEditor(notes);
        System.out.println("On disk: \"" + notes.onDisk() + "\"");

        ReadOnlyDocument contract = new ReadOnlyDocument("Signed by Ravi");
        System.out.println("Reading: " + contract.read());
        // closeEditor(contract);   // does not compile: a ReadOnlyDocument is not Editable
    }
}
