package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.V;

public final class h {
    public final V a;
    public final boolean b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;
    public final Long h;
    public final long i;
    public final ArrayList j;

    public h(V v0, boolean z, String s, long v1, long v2, long v3, int v4, Long long0, long v5) {
        A.checkNotNullParameter(v0, "canonicalPath");
        A.checkNotNullParameter(s, "comment");
        super();
        this.a = v0;
        this.b = z;
        this.c = s;
        this.d = v1;
        this.e = v2;
        this.f = v3;
        this.g = v4;
        this.h = long0;
        this.i = v5;
        this.j = new ArrayList();
    }

    public h(V v0, boolean z, String s, long v1, long v2, long v3, int v4, Long long0, long v5, int v6, s s1) {
        this(v0, ((v6 & 2) == 0 ? z : false), ((v6 & 4) == 0 ? s : ""), ((v6 & 8) == 0 ? v1 : -1L), ((v6 & 16) == 0 ? v2 : -1L), ((v6 & 0x20) == 0 ? v3 : -1L), ((v6 & 0x40) == 0 ? v4 : -1), ((v6 & 0x80) == 0 ? long0 : null), ((v6 & 0x100) == 0 ? v5 : -1L));
    }

    public final V getCanonicalPath() {
        return this.a;
    }

    public final List getChildren() {
        return this.j;
    }

    public final String getComment() {
        return this.c;
    }

    public final long getCompressedSize() {
        return this.e;
    }

    public final int getCompressionMethod() {
        return this.g;
    }

    public final long getCrc() {
        return this.d;
    }

    public final Long getLastModifiedAtMillis() {
        return this.h;
    }

    public final long getOffset() {
        return this.i;
    }

    public final long getSize() {
        return this.f;
    }

    public final boolean isDirectory() {
        return this.b;
    }
}

