package Qb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p {
    public p(s s0) {
        super();
    }

    public final void register(String s, t t0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(t0, "listener");
        q.access$getLISTENERS$cp().put(s, t0);
    }

    public final void unregister(String s) {
        q.access$getLISTENERS$cp().remove(s);
        q.access$getPROGRESSES$cp().remove(s);
    }
}

