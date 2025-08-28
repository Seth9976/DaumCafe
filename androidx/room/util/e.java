package androidx.room.util;

import kotlin.jvm.internal.A;

public final class e implements Comparable {
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public e(int v, int v1, String s, String s1) {
        A.checkNotNullParameter(s, "from");
        A.checkNotNullParameter(s1, "to");
        super();
        this.b = v;
        this.c = v1;
        this.d = s;
        this.e = s1;
    }

    public int compareTo(e e0) {
        A.checkNotNullParameter(e0, "other");
        int v = this.b - e0.b;
        return v == 0 ? this.c - e0.c : v;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((e)object0));
    }

    public final String getFrom() {
        return this.d;
    }

    public final int getId() {
        return this.b;
    }

    public final int getSequence() {
        return this.c;
    }

    public final String getTo() {
        return this.e;
    }
}

