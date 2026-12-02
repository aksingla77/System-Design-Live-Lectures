package slide13_documents.after;

// Only documents that can really save implement this
interface Editable {
    void type(String more);

    void save();
}
