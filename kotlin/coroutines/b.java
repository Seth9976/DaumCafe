package kotlin.coroutines;

import kotlin.jvm.internal.A;

public abstract class b implements l {
    public final U7.l b;
    public final l c;

    public b(l l0, U7.l l1) {
        A.checkNotNullParameter(l0, "baseKey");
        A.checkNotNullParameter(l1, "safeCast");
        super();
        this.b = l1;
        if(l0 instanceof b) {
            l0 = ((b)l0).c;
        }
        this.c = l0;
    }

    public final boolean isSubKey$kotlin_stdlib(l l0) {
        A.checkNotNullParameter(l0, "key");
        return l0 == this || this.c == l0;
    }

    public final k tryCast$kotlin_stdlib(k k0) {
        A.checkNotNullParameter(k0, "element");
        return (k)this.b.invoke(k0);
    }
}

