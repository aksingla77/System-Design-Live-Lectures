package slide13_documents.before;

class ReadOnlyDocument extends Document {
    @Override
    void save() {
        // can't save, so do nothing
    }
}
