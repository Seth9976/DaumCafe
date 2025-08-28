package androidx.compose.runtime.snapshots;

public abstract class z {
    public static final Object a;

    static {
        z.a = new Object();
    }

    public static final Object access$getSync$p() {
        return z.a;
    }

    public static final Void access$invalidIteratorSet() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    public static final Void access$modificationError() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final void access$validateRange(int v, int v1) {
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index (" + v + ") is out of bound of [0, " + v1 + ')');
        }
    }
}

