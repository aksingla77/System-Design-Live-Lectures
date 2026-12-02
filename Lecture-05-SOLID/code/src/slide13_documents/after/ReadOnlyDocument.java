package slide13_documents.after;

// No save(), no type(). Nothing to fake.
class ReadOnlyDocument extends Document {
    ReadOnlyDocument(String text) {
        this.text = text;
    }
}
