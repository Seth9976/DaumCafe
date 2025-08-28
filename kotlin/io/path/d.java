package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public final int a;
    public int b;
    public final ArrayList c;
    public Path d;

    public d() {
        this(0, 1, null);
    }

    public d(int v) {
        super();
        this.a = v;
        this.c = new ArrayList();
    }

    public d(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0x40;
        }
        this(v);
    }

    public final void collect(Exception exception0) {
        A.checkNotNullParameter(exception0, "exception");
        ++this.b;
        ArrayList arrayList0 = this.c;
        if(arrayList0.size() < this.a) {
            if(this.d != null) {
                Throwable throwable0 = new FileSystemException(String.valueOf(this.d)).initCause(exception0);
                A.checkNotNull(throwable0, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception0 = (FileSystemException)throwable0;
            }
            arrayList0.add(exception0);
        }
    }

    public final void enterEntry(Path path0) {
        A.checkNotNullParameter(path0, "name");
        this.d = this.d == null ? null : this.d.resolve(path0);
    }

    public final void exitEntry(Path path0) {
        A.checkNotNullParameter(path0, "name");
        Path path1 = null;
        if(!A.areEqual(path0, (this.d == null ? null : this.d.getFileName()))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.d;
        if(path2 != null) {
            path1 = path2.getParent();
        }
        this.d = path1;
    }

    public final List getCollectedExceptions() {
        return this.c;
    }

    public final Path getPath() {
        return this.d;
    }

    public final int getTotalExceptions() {
        return this.b;
    }

    public final void setPath(Path path0) {
        this.d = path0;
    }
}

