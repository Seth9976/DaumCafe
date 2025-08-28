package kotlin.time;

import kotlin.jvm.internal.A;

public abstract class d {
    public static int compareTo(e e0, e e1) {
        A.checkNotNullParameter(e1, "other");
        return g.compareTo-LRDsOJo(((z)e0).minus-UwyO8pc(e1), g.Companion.getZERO-UwyO8pc());
    }

    public static boolean hasNotPassedNow(e e0) {
        return w.hasNotPassedNow(e0);
    }

    public static boolean hasPassedNow(e e0) {
        return w.hasPassedNow(e0);
    }

    public static e minus-LRDsOJo(e e0, long v) {
        return ((z)e0).plus-LRDsOJo(g.unaryMinus-UwyO8pc(v));
    }
}

