package kotlin.io;

import U7.l;
import U7.p;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.t;

public final class n implements t {
    public final File a;
    public final FileWalkDirection b;
    public final l c;
    public final l d;
    public final p e;
    public final int f;

    public n(File file0, FileWalkDirection fileWalkDirection0) {
        A.checkNotNullParameter(file0, "start");
        A.checkNotNullParameter(fileWalkDirection0, "direction");
        this(file0, fileWalkDirection0, null, null, null, 0x7FFFFFFF);
    }

    public n(File file0, FileWalkDirection fileWalkDirection0, int v, s s0) {
        if((v & 2) != 0) {
            fileWalkDirection0 = FileWalkDirection.TOP_DOWN;
        }
        this(file0, fileWalkDirection0);
    }

    public n(File file0, FileWalkDirection fileWalkDirection0, l l0, l l1, p p0, int v) {
        super();
        this.a = file0;
        this.b = fileWalkDirection0;
        this.c = l0;
        this.d = l1;
        this.e = p0;
        this.f = v;
    }

    public static final FileWalkDirection access$getDirection$p(n n0) {
        return n0.b;
    }

    public static final int access$getMaxDepth$p(n n0) {
        return n0.f;
    }

    public static final l access$getOnEnter$p(n n0) {
        return n0.c;
    }

    public static final p access$getOnFail$p(n n0) {
        return n0.e;
    }

    public static final l access$getOnLeave$p(n n0) {
        return n0.d;
    }

    public static final File access$getStart$p(n n0) {
        return n0.a;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new kotlin.io.l(this);
    }

    public final n maxDepth(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException("depth must be positive, but was " + v + '.');
        }
        return new n(this.a, this.b, this.c, this.d, this.e, v);
    }

    public final n onEnter(l l0) {
        A.checkNotNullParameter(l0, "function");
        return new n(this.a, this.b, l0, this.d, this.e, this.f);
    }

    public final n onFail(p p0) {
        A.checkNotNullParameter(p0, "function");
        return new n(this.a, this.b, this.c, this.d, p0, this.f);
    }

    public final n onLeave(l l0) {
        A.checkNotNullParameter(l0, "function");
        return new n(this.a, this.b, this.c, l0, this.e, this.f);
    }
}

