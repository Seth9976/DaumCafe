package androidx.datastore.preferences.protobuf;

class Utf8.UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8.UnpairedSurrogateException(int v, int v1) {
        super("Unpaired surrogate at index " + v + " of " + v1);
    }
}

