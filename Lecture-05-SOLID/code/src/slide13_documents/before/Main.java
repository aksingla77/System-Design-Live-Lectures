package slide13_documents.before;

public class Main {
    static void closeEditor(Document doc) {
        doc.save();
        System.out.println("All changes saved");
    }

    public static void main(String[] args) {
        Document notes = new Document();
        notes.type("Meeting at 5");
        closeEditor(notes);
        System.out.println("On disk: \"" + notes.onDisk() + "\"");

        Document contract = new ReadOnlyDocument();
        contract.type("Signed by Ravi");
        closeEditor(contract);          // says "All changes saved"
        System.out.println("On disk: \"" + contract.onDisk() + "\"");   // empty. Data lost.
    }
}
