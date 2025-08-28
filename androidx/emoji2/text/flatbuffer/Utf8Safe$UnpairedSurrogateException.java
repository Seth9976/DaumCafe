package androidx.emoji2.text.flatbuffer;

class Utf8Safe.UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8Safe.UnpairedSurrogateException(int v, int v1) {
        super("Unpaired surrogate at index " + v + " of " + v1);
    }
}

