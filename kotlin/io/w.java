package kotlin.io;

import java.io.BufferedReader;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.sequences.t;

public final class w implements t {
    public final BufferedReader a;

    public w(BufferedReader bufferedReader0) {
        A.checkNotNullParameter(bufferedReader0, "reader");
        super();
        this.a = bufferedReader0;
    }

    public static final BufferedReader access$getReader$p(w w0) {
        return w0.a;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new v(this);
    }
}

