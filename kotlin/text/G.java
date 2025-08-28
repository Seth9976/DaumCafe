package kotlin.text;

import U7.p;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.sequences.t;

public final class g implements t {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final p d;

    public g(CharSequence charSequence0, int v, int v1, p p0) {
        A.checkNotNullParameter(charSequence0, "input");
        A.checkNotNullParameter(p0, "getNextMatch");
        super();
        this.a = charSequence0;
        this.b = v;
        this.c = v1;
        this.d = p0;
    }

    public static final p access$getGetNextMatch$p(g g0) {
        return g0.d;
    }

    public static final CharSequence access$getInput$p(g g0) {
        return g0.a;
    }

    public static final int access$getLimit$p(g g0) {
        return g0.c;
    }

    public static final int access$getStartIndex$p(g g0) {
        return g0.b;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new f(this);
    }
}

